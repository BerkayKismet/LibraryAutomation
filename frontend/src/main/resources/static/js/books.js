const API_BASE_URL = 'http://localhost:8080';

async function getBooks() {
    try {
        const response = await fetch(`${API_BASE_URL}/api/books`, {
            headers: {
                'Authorization': `Bearer ${localStorage.getItem('token')}`
            }
        });

        if (response.ok) {
            return await response.json();
        } else {
            throw new Error('Kitaplar alınamadı');
        }
    } catch (error) {
        console.error('Kitap listesi hatası:', error);
        alert('Kitaplar yüklenirken bir hata oluştu.');
        return [];
    }
}

async function addBook(bookData) {
    try {
        const response = await fetch(`${API_BASE_URL}/api/books`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${localStorage.getItem('token')}`
            },
            body: JSON.stringify(bookData)
        });

        if (response.ok) {
            alert('Kitap başarıyla eklendi!');
            window.location.href = 'books.html';
        } else {
            throw new Error('Kitap eklenemedi');
        }
    } catch (error) {
        console.error('Kitap ekleme hatası:', error);
        alert('Kitap eklenirken bir hata oluştu.');
    }
}

async function borrowBook(bookId) {
    try {
        const response = await fetch(`${API_BASE_URL}/api/loans`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${localStorage.getItem('token')}`
            },
            body: JSON.stringify({ bookId })
        });

        if (response.ok) {
            alert('Kitap başarıyla ödünç alındı!');
            loadBooks();
        } else {
            throw new Error('Kitap ödünç alınamadı');
        }
    } catch (error) {
        console.error('Kitap ödünç alma hatası:', error);
        alert('Kitap ödünç alınırken bir hata oluştu.');
    }
}

function displayBooks(books) {
    const bookList = document.getElementById('bookList');
    if (!bookList) return;

    bookList.innerHTML = '';
    books.forEach(book => {
        const bookCard = document.createElement('div');
        bookCard.className = 'book-card';
        
        let actionButton = '';
        if (book.availableCopies > 0) {
            actionButton = `<button onclick="borrowBook(${book.id})">Ödünç Al</button>`;
        } else if (book.canReserve) {
            actionButton = `<button onclick="reserveBook(${book.id})">Rezerve Et</button>`;
        } else {
            actionButton = `<button disabled>Müsait Değil</button>`;
        }
        
        bookCard.innerHTML = `
            <div class="book-info">
                <h3>${book.title}</h3>
                <p><strong>Yazar:</strong> ${book.author}</p>
                ${book.category ? `<p><strong>Kategori:</strong> ${book.category}</p>` : ''}
                ${book.isbn ? `<p><strong>ISBN:</strong> ${book.isbn}</p>` : ''}
                ${book.publisher ? `<p><strong>Yayınevi:</strong> ${book.publisher}</p>` : ''}
                ${book.publicationYear ? `<p><strong>Yayın Yılı:</strong> ${book.publicationYear}</p>` : ''}
                <p><strong>Müsait Kopya:</strong> ${book.availableCopies}/${book.totalCopies}</p>
                ${book.rating > 0 ? `<p><strong>Değerlendirme:</strong> ${book.rating.toFixed(1)} ⭐ (${book.ratingCount} değerlendirme)</p>` : ''}
                ${book.activeReservations > 0 ? `<p><strong>Aktif Rezervasyon:</strong> ${book.activeReservations}</p>` : ''}
            </div>
            <div class="book-actions">
                ${actionButton}
                <button onclick="viewBookDetails(${book.id})">Detaylar</button>
                <button onclick="rateBook(${book.id})">Değerlendir</button>
            </div>
        `;
        bookList.appendChild(bookCard);
    });
}

async function reserveBook(bookId) {
    try {
        const userId = localStorage.getItem('userId');
        if (!userId) {
            alert('Lütfen giriş yapın');
            return;
        }

        const response = await fetch(`${API_BASE_URL}/api/reservations`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${localStorage.getItem('token')}`
            },
            body: JSON.stringify({ userId: parseInt(userId), bookId })
        });

        if (response.ok) {
            alert('Kitap başarıyla rezerve edildi!');
            loadBooks();
        } else {
            const errorText = await response.text();
            alert('Rezervasyon hatası: ' + errorText);
        }
    } catch (error) {
        console.error('Rezervasyon hatası:', error);
        alert('Kitap rezerve edilirken bir hata oluştu.');
    }
}

async function rateBook(bookId) {
    const rating = prompt('Kitaba 1-5 arası puan verin:');
    if (rating && rating >= 1 && rating <= 5) {
        try {
            const response = await fetch(`${API_BASE_URL}/api/books/${bookId}/rating?rating=${rating}`, {
                method: 'PUT',
                headers: {
                    'Authorization': `Bearer ${localStorage.getItem('token')}`
                }
            });

            if (response.ok) {
                alert('Değerlendirmeniz kaydedildi!');
                loadBooks();
            } else {
                alert('Değerlendirme kaydedilemedi.');
            }
        } catch (error) {
            console.error('Değerlendirme hatası:', error);
            alert('Değerlendirme yapılırken bir hata oluştu.');
        }
    }
}

async function viewBookDetails(bookId) {
    try {
        const response = await fetch(`${API_BASE_URL}/api/books/${bookId}`, {
            headers: {
                'Authorization': `Bearer ${localStorage.getItem('token')}`
            }
        });

        if (response.ok) {
            const book = await response.json();
            let details = `
                <h3>${book.title}</h3>
                <p><strong>Yazar:</strong> ${book.author}</p>
                ${book.category ? `<p><strong>Kategori:</strong> ${book.category}</p>` : ''}
                ${book.isbn ? `<p><strong>ISBN:</strong> ${book.isbn}</p>` : ''}
                ${book.publisher ? `<p><strong>Yayınevi:</strong> ${book.publisher}</p>` : ''}
                ${book.publicationYear ? `<p><strong>Yayın Yılı:</strong> ${book.publicationYear}</p>` : ''}
                ${book.description ? `<p><strong>Açıklama:</strong> ${book.description}</p>` : ''}
                <p><strong>Müsait Kopya:</strong> ${book.availableCopies}/${book.totalCopies}</p>
                ${book.rating > 0 ? `<p><strong>Değerlendirme:</strong> ${book.rating.toFixed(1)} ⭐ (${book.ratingCount} değerlendirme)</p>` : ''}
            `;
            alert(details);
        }
    } catch (error) {
        console.error('Kitap detayları hatası:', error);
    }
}

async function loadCategories() {
    try {
        const response = await fetch(`${API_BASE_URL}/api/books/categories`, {
            headers: {
                'Authorization': `Bearer ${localStorage.getItem('token')}`
            }
        });

        if (response.ok) {
            const categories = await response.json();
            const categorySelect = document.getElementById('categoryFilter');
            if (categorySelect) {
                categorySelect.innerHTML = '<option value="">Tüm Kategoriler</option>';
                categories.forEach(category => {
                    const option = document.createElement('option');
                    option.value = category;
                    option.textContent = category;
                    categorySelect.appendChild(option);
                });
            }
        }
    } catch (error) {
        console.error('Kategoriler yüklenirken hata:', error);
    }
}

async function searchWithFilters() {
    const title = document.getElementById('searchKeyword').value || null;
    const category = document.getElementById('categoryFilter').value || null;
    const publisher = document.getElementById('publisherFilter').value || null;
    const publicationYear = document.getElementById('yearFilter').value ? 
                           parseInt(document.getElementById('yearFilter').value) : null;

    try {
        const params = new URLSearchParams();
        if (title) params.append('title', title);
        if (category) params.append('category', category);
        if (publisher) params.append('publisher', publisher);
        if (publicationYear) params.append('publicationYear', publicationYear);

        const response = await fetch(`${API_BASE_URL}/api/books/search/filters?${params}`, {
            headers: {
                'Authorization': `Bearer ${localStorage.getItem('token')}`
            }
        });

        if (response.ok) {
            const books = await response.json();
            displayBooks(books);
        } else {
            throw new Error('Arama başarısız');
        }
    } catch (error) {
        console.error('Filtreleme hatası:', error);
        alert('Arama yapılırken bir hata oluştu.');
    }
}

function clearFilters() {
    document.getElementById('searchKeyword').value = '';
    document.getElementById('categoryFilter').value = '';
    document.getElementById('publisherFilter').value = '';
    document.getElementById('yearFilter').value = '';
    loadBooks();
}

async function loadBooks() {
    const books = await getBooks();
    displayBooks(books);
}

// Form event listeners
document.addEventListener('DOMContentLoaded', () => {
    const addBookForm = document.getElementById('addBookForm');
    if (addBookForm) {
        addBookForm.addEventListener('submit', (e) => {
            e.preventDefault();
            const bookData = {
                title: document.getElementById('title').value,
                author: document.getElementById('author').value,
                isbn: document.getElementById('isbn').value || null,
                publisher: document.getElementById('publisher').value || null,
                publicationYear: document.getElementById('publicationYear').value ? 
                               parseInt(document.getElementById('publicationYear').value) : null,
                category: document.getElementById('category').value || null,
                description: document.getElementById('description').value || null,
                totalCopies: parseInt(document.getElementById('totalCopies').value) || 1,
                availableCopies: parseInt(document.getElementById('totalCopies').value) || 1
            };
            addBook(bookData);
        });
    }

    // Kitapları ve kategorileri yükle
    if (document.getElementById('bookList')) {
        loadBooks();
        loadCategories();
    }

    // Enter tuşu ile arama
    const searchKeyword = document.getElementById('searchKeyword');
    if (searchKeyword) {
        searchKeyword.addEventListener('keypress', (e) => {
            if (e.key === 'Enter') {
                searchWithFilters();
            }
        });
    }
}); 