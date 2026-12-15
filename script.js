const STORAGE_KEY = "anitrack.anime-list.v1";
const statuses = ["Watching", "Completed", "Plan to Watch", "On Hold", "Dropped"];
const posterPalettes = [
  "linear-gradient(145deg, #667c91, #d77f70)",
  "linear-gradient(145deg, #435567, #b97869)",
  "linear-gradient(145deg, #34465c, #c79567)",
  "linear-gradient(145deg, #66556f, #df9275)",
  "linear-gradient(145deg, #354d5b, #b66e68)",
  "linear-gradient(145deg, #3e4f71, #d09074)",
  "linear-gradient(145deg, #66534c, #bc786f)",
  "linear-gradient(145deg, #4a5d69, #d9a276)"
];
const starterAnime = [
  { title: "Frieren: Beyond Journey's End", status: "Watching", genre: "Adventure · Fantasy", episodes: 18, totalEpisodes: 28, rating: 10 },
  { title: "Attack on Titan", status: "Completed", genre: "Action · Drama", episodes: 87, totalEpisodes: 87, rating: 9 },
  { title: "Spy x Family", status: "Watching", genre: "Comedy · Action", episodes: 17, totalEpisodes: 37, rating: 8 },
  { title: "Demon Slayer", status: "Plan to Watch", genre: "Action · Fantasy", episodes: 0, totalEpisodes: 63, rating: null },
  { title: "Violet Evergarden", status: "Completed", genre: "Drama · Slice of Life", episodes: 13, totalEpisodes: 13, rating: 10 },
  { title: "Jujutsu Kaisen", status: "On Hold", genre: "Action · Supernatural", episodes: 12, totalEpisodes: 47, rating: 8 },
  { title: "Haikyu!!", status: "Plan to Watch", genre: "Sports · Comedy", episodes: 0, totalEpisodes: 85, rating: null },
  { title: "Death Note", status: "Completed", genre: "Mystery · Thriller", episodes: 37, totalEpisodes: 37, rating: 9 }
];

const body = document.body;
const grid = document.getElementById("animeGrid");
const searchInput = document.getElementById("searchInput");
const sortSelect = document.getElementById("sortSelect");
const dialog = document.getElementById("animeDialog");
const form = document.getElementById("animeForm");
const toast = document.getElementById("toast");
const sidebar = document.getElementById("sidebar");
let activeFilter = "All";
let animeList = loadAnime();

function showToast(message) {
  toast.textContent = message;
  toast.classList.add("show");
  clearTimeout(showToast.timeout);
  showToast.timeout = setTimeout(() => toast.classList.remove("show"), 2300);
}

function loadAnime() {
  try {
    const saved = localStorage.getItem(STORAGE_KEY);
    if (!saved) return starterAnime.map((anime, index) => ({
      ...anime,
      id: createId(),
      createdAt: Date.now() - (starterAnime.length - index) * 1000
    }));
    const parsed = JSON.parse(saved);
    if (!Array.isArray(parsed)) throw new Error("Saved anime list has an invalid format.");
    return parsed.filter(isValidAnime);
  } catch (error) {
    console.error("Could not load the saved anime list.", error);
    return starterAnime.map((anime, index) => ({
      ...anime,
      id: createId(),
      createdAt: Date.now() - (starterAnime.length - index) * 1000
    }));
  }
}

function createId() {
  return `${Date.now()}-${Math.random().toString(36).slice(2, 9)}`;
}

function isValidAnime(item) {
  return item && typeof item.id === "string" && typeof item.title === "string" &&
    statuses.includes(item.status) && Number.isFinite(item.episodes) &&
    Number.isFinite(item.totalEpisodes) &&
    (item.rating === null || (Number.isFinite(item.rating) && item.rating >= 1 && item.rating <= 10));
}

function saveAnime() {
  try {
    localStorage.setItem(STORAGE_KEY, JSON.stringify(animeList));
    return true;
  } catch (error) {
    console.error("Could not save the anime list.", error);
    showToast("Couldn't save changes. Check your browser storage settings.");
    return false;
  }
}

function updateStats() {
  const countByStatus = (status) => animeList.filter((anime) => anime.status === status).length;
  const ratedAnime = animeList.filter((anime) => anime.rating !== null);
  const average = ratedAnime.length
    ? (ratedAnime.reduce((sum, anime) => sum + anime.rating, 0) / ratedAnime.length).toFixed(1)
    : "—";
  document.getElementById("allCount").textContent = animeList.length;
  document.getElementById("watchingCount").textContent = countByStatus("Watching");
  document.getElementById("completedCount").textContent = countByStatus("Completed");
  document.getElementById("planCount").textContent = countByStatus("Plan to Watch");
  document.getElementById("holdCount").textContent = countByStatus("On Hold");
  document.getElementById("droppedCount").textContent = countByStatus("Dropped");
  document.getElementById("statTotal").textContent = animeList.length;
  document.getElementById("statWatching").textContent = countByStatus("Watching");
  document.getElementById("statEpisodes").textContent = animeList
    .filter((anime) => anime.status !== "Plan to Watch")
    .reduce((sum, anime) => sum + anime.episodes, 0);
  document.getElementById("statRating").textContent = average;
}

function makeElement(tag, className, text) {
  const element = document.createElement(tag);
  if (className) element.className = className;
  if (text !== undefined) element.textContent = text;
  return element;
}

function createAnimeCard(anime, index) {
  const card = makeElement("article", "anime-card");
  const poster = makeElement("div", "poster");
  poster.style.setProperty("--poster-bg", posterPalettes[index % posterPalettes.length]);

  const initial = anime.title.trim().charAt(0).toUpperCase();
  poster.append(makeElement("span", "poster-initial", initial));
  poster.append(makeElement("span", "poster-title", anime.title));
  poster.append(makeElement("span", "status-badge", anime.status));

  const bodyContent = makeElement("div", "card-body");
  const titleRow = makeElement("div", "card-title-row");
  titleRow.append(makeElement("h3", "card-title", anime.title));
  if (anime.rating !== null) titleRow.append(makeElement("span", "card-rating", `★ ${anime.rating}`));
  bodyContent.append(titleRow);
  bodyContent.append(makeElement("p", "card-genre", anime.genre || "Anime"));

  const episodeRow = makeElement("div", "episode-row");
  episodeRow.append(makeElement("span", "", "Episodes"));
  episodeRow.append(makeElement("strong", "", anime.totalEpisodes > 0
    ? `${anime.episodes} / ${anime.totalEpisodes}`
    : `${anime.episodes} watched`));
  bodyContent.append(episodeRow);
  const progress = makeElement("div", "episode-progress");
  const progressFill = makeElement("span");
  const percentage = anime.totalEpisodes > 0
    ? Math.min(100, (anime.episodes / anime.totalEpisodes) * 100)
    : 0;
  progressFill.style.width = `${percentage}%`;
  progress.append(progressFill);
  bodyContent.append(progress);

  const actions = makeElement("div", "card-actions");
  const editButton = makeElement("button", "card-action", "Edit");
  editButton.type = "button";
  editButton.addEventListener("click", () => openEditDialog(anime.id));
  const deleteButton = makeElement("button", "card-action delete", "Remove");
  deleteButton.type = "button";
  deleteButton.addEventListener("click", () => removeAnime(anime.id));
  actions.append(editButton, deleteButton);
  bodyContent.append(actions);
  card.append(poster, bodyContent);
  return card;
}

function renderAnime() {
  const query = searchInput.value.trim().toLocaleLowerCase();
  let visibleAnime = animeList.filter((anime) => {
    const matchesStatus = activeFilter === "All" || anime.status === activeFilter;
    const matchesQuery = `${anime.title} ${anime.genre}`.toLocaleLowerCase().includes(query);
    return matchesStatus && matchesQuery;
  });

  switch (sortSelect.value) {
    case "title":
      visibleAnime.sort((a, b) => a.title.localeCompare(b.title));
      break;
    case "rating":
      visibleAnime.sort((a, b) => (b.rating || 0) - (a.rating || 0) || a.title.localeCompare(b.title));
      break;
    case "episodes":
      visibleAnime.sort((a, b) => b.episodes - a.episodes || a.title.localeCompare(b.title));
      break;
    default:
      visibleAnime.sort((a, b) => (b.createdAt || 0) - (a.createdAt || 0));
  }

  grid.replaceChildren(...visibleAnime.map(createAnimeCard));
  document.getElementById("visibleCount").textContent = visibleAnime.length;
  document.getElementById("emptyState").hidden = visibleAnime.length > 0;
  updateStats();
}

function setFilter(filter) {
  activeFilter = filter;
  document.querySelectorAll("[data-filter]").forEach((button) => {
    button.classList.toggle("active", button.dataset.filter === filter);
  });
  const displayName = filter === "All" ? "All anime" : filter === "Plan to Watch" ? "Plan to watch" : filter;
  document.getElementById("breadcrumbCurrent").textContent = displayName;
  document.getElementById("listTitle").firstChild.textContent = displayName + " ";
  renderAnime();
  sidebar.classList.remove("open");
}

function openAddDialog() {
  form.reset();
  document.getElementById("animeId").value = "";
  document.getElementById("animeStatus").value =
    activeFilter !== "All" ? activeFilter : "Plan to Watch";
  document.getElementById("dialogTitle").textContent = "Add anime";
  document.getElementById("saveAnimeButton").textContent = "Save anime";
  dialog.showModal();
  document.getElementById("animeTitle").focus();
}

function openEditDialog(id) {
  const anime = animeList.find((item) => item.id === id);
  if (!anime) return;
  document.getElementById("animeId").value = anime.id;
  document.getElementById("animeTitle").value = anime.title;
  document.getElementById("animeStatus").value = anime.status;
  document.getElementById("animeGenre").value = anime.genre;
  document.getElementById("animeEpisodes").value = anime.episodes;
  document.getElementById("animeTotalEpisodes").value = anime.totalEpisodes || "";
  document.getElementById("animeRating").value = anime.rating ?? "";
  document.getElementById("dialogTitle").textContent = "Edit anime";
  document.getElementById("saveAnimeButton").textContent = "Save changes";
  dialog.showModal();
  document.getElementById("animeTitle").focus();
}

function removeAnime(id) {
  const anime = animeList.find((item) => item.id === id);
  if (!anime || !window.confirm(`Remove "${anime.title}" from your list?`)) return;
  animeList = animeList.filter((item) => item.id !== id);
  if (saveAnime()) {
    renderAnime();
    showToast("Anime removed from your list");
  }
}

document.querySelectorAll("[data-filter]").forEach((button) => {
  button.addEventListener("click", () => setFilter(button.dataset.filter));
});

document.getElementById("addButton").addEventListener("click", openAddDialog);
document.getElementById("heroAddButton").addEventListener("click", openAddDialog);
document.getElementById("emptyAddButton").addEventListener("click", openAddDialog);
document.getElementById("closeDialog").addEventListener("click", () => dialog.close());
document.getElementById("cancelDialog").addEventListener("click", () => dialog.close());
document.getElementById("menuButton").addEventListener("click", () => sidebar.classList.toggle("open"));
document.getElementById("themeToggle").addEventListener("click", () => {
  body.classList.toggle("dark");
  try {
    localStorage.setItem("anitrack.dark-mode", body.classList.contains("dark") ? "true" : "false");
  } catch (error) {
    console.error("Could not save the appearance preference.", error);
    showToast("Couldn't save appearance preference.");
  }
});
searchInput.addEventListener("input", renderAnime);
sortSelect.addEventListener("change", renderAnime);

form.addEventListener("submit", (event) => {
  event.preventDefault();
  const title = document.getElementById("animeTitle").value.trim();
  const status = document.getElementById("animeStatus").value;
  const genre = document.getElementById("animeGenre").value.trim();
  const episodes = Number(document.getElementById("animeEpisodes").value);
  const totalInput = document.getElementById("animeTotalEpisodes").value;
  const totalEpisodes = totalInput ? Number(totalInput) : 0;
  const ratingInput = document.getElementById("animeRating").value;
  const rating = ratingInput ? Number(ratingInput) : null;

  if (!title || !statuses.includes(status) || !Number.isInteger(episodes) || episodes < 0 ||
      !Number.isInteger(totalEpisodes) || totalEpisodes < 0 ||
      (totalEpisodes > 0 && episodes > totalEpisodes) ||
      (rating !== null && (!Number.isInteger(rating) || rating < 1 || rating > 10))) {
    showToast("Check the title, episode counts, and rating.");
    return;
  }

  const id = document.getElementById("animeId").value;
  if (id) {
    const existing = animeList.find((anime) => anime.id === id);
    if (!existing) {
      showToast("That anime is no longer in your list.");
      dialog.close();
      return;
    }
    Object.assign(existing, { title, status, genre, episodes, totalEpisodes, rating });
  } else {
    animeList.push({ id: createId(), title, status, genre, episodes, totalEpisodes, rating, createdAt: Date.now() });
  }

  if (saveAnime()) {
    dialog.close();
    renderAnime();
    showToast(id ? "Anime details updated" : "Anime added to your list");
  }
});

try {
  if (localStorage.getItem("anitrack.dark-mode") === "true") body.classList.add("dark");
} catch (error) {
  console.error("Could not read the appearance preference.", error);
}

renderAnime();
