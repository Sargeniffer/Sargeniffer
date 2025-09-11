document.addEventListener('DOMContentLoaded', () => {
  const searchInput = document.getElementById('searchInput');
  const searchBtn = document.getElementById('searchBtn');
  const resetBtn = document.getElementById('resetBtn');
  const cardContainer = document.getElementById('cardContainer');

  // 🔧 Render cards with dynamic image paths
  function renderCards(cards) {
    cardContainer.innerHTML = '';

    if (!cards || cards.length === 0) {
      cardContainer.innerHTML = '<p>No cards to display.</p>';
      return;
    }

    cardContainer.innerHTML = cards.map(card => {
      const imageURL = `/images/${card.name}.jpg`;

      return `
        <div class="card ${card.type.toLowerCase()} ${card.rarity === 'Ultra Rare' ? 'ultra-rare' : ''}">
          <div class="card-image">
            <img src="${imageURL}" alt="${card.name}" onerror="this.onerror=null;this.src='/images/default.jpg';" />
          </div>
          <h3>${card.name}</h3>
          <p><strong>Type:</strong> ${card.type}</p>
          <p><strong>Rarity:</strong> ${card.rarity}</p>
          <p><strong>HP:</strong> ${card.hp}</p>
          <p><strong>Price:</strong> £${card.price}</p>
        </div>
      `;
    }).join('');
  }

  // 🔄 Load all cards
  async function loadAllCards() {
    try {
      const resp = await fetch('http://localhost:8080/cards');
      const allCards = await resp.json();
      renderCards(allCards);
    } catch (err) {
      console.error('Failed to load cards:', err);
      cardContainer.innerHTML = '<p>Error loading cards. Please try again later.</p>';
    }
  }

  // 🔍 Search by name
  async function searchCards() {
    const name = searchInput.value.trim();
    if (!name) {
      loadAllCards();
      return;
    }

    try {
      const resp = await fetch(`http://localhost:8080/cards/search?name=${encodeURIComponent(name)}`);
      const results = await resp.json();
      renderCards(results);
    } catch (err) {
      console.error('Search failed:', err);
      cardContainer.innerHTML = '<p>Error searching cards. Please try again later.</p>';
    }
  }

  // 🧠 Event listeners
  searchBtn.addEventListener('click', searchCards);
  resetBtn.addEventListener('click', () => {
    searchInput.value = '';
    loadAllCards();
  });

  // 🚀 Initial load
  loadAllCards();
});




