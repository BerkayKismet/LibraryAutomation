// API URL'leri
const USER_SERVICE_URL = 'http://user-service:8081/api';
const BOOK_SERVICE_URL = 'http://book-service:8082/api';
const LOAN_SERVICE_URL = 'http://loan-service:8083/api';
const NOTIFICATION_SERVICE_URL = 'http://notification-service:8084/api';

// Oturum yönetimi
let currentUser = JSON.parse(localStorage.getItem('currentUser'));

// Sayfa yüklendiğinde çalışacak fonksiyonlar
document.addEventListener('DOMContentLoaded', () => {
    // Giriş formu kontrolü
    const loginForm = document.getElementById('loginForm');
    if (loginForm) {
        loginForm.addEventListener('submit', handleLogin);
    }

    // Kayıt formu kontrolü
    const registerForm = document.getElementById('registerForm');
    if (registerForm) {
        registerForm.addEventListener('submit', handleRegister);
    }

    // Çıkış butonu kontrolü
    const logoutBtn = document.getElementById('logoutBtn');
    if (logoutBtn) {
        logoutBtn.addEventListener('click', handleLogout);
    }

    // Kitap ekleme formu kontrolü
    const addBookForm = document.getElementById('addBookForm');
    if (addBookForm) {
        addBookForm.addEventListener('submit', handleAddBook);
    }

    // Kitap güncelleme formu kontrolü
    const editBookForm = document.getElementById('editBookForm');
    if (editBookForm) {
        editBookForm.addEventListener('submit', handleEditBook);
    }

    // Arama çubuğu kontrolü
    const searchInput = document.getElementById('searchInput');
    if (searchInput) {
        searchInput.addEventListener('input', handleSearch);
    }

    // Sayfa içeriğini yükle
    loadPageContent();
});

// Hata yönetimi için yardımcı fonksiyon
async function handleResponse(response) {
    if (response.ok) {
        return await response.json();
    } else {
        const error = await response.json();
        throw new Error(error.message || 'Bir hata oluştu. Lütfen tekrar deneyin.');
    }
}

// Giriş işlemi
async function handleLogin(e) {
    e.preventDefault();
    const email = document.getElementById('email').value;
    const password = document.getElementById('password').value;

    try {
        const response = await fetch(`${USER_SERVICE_URL}/users/login`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ email, password })
        });

        const data = await handleResponse(response);
        localStorage.setItem('currentUser', JSON.stringify(data));
        window.location.href = '/books';
    } catch (error) {
        console.error('Giriş hatası:', error);
        alert(error.message);
    }
}

// Kayıt işlemi
async function handleRegister(e) {
    e.preventDefault();
    const email = document.getElementById('email').value;
    const password = document.getElementById('password').value;

    try {
        const response = await fetch(`${USER_SERVICE_URL}/users/register`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ email, password })
        });

        if (response.ok) {
            const data = await response.json();
            localStorage.setItem('currentUser', JSON.stringify(data));
            alert('Kayıt başarılı! Kitaplar sayfasına yönlendiriliyorsunuz.');
            window.location.href = '/books';
        } else {
            const error = await response.json();
            alert(error.message || 'Kayıt başarısız. Lütfen tekrar deneyin.');
        }
    } catch (error) {
        console.error('Kayıt hatası:', error);
        alert('Bir hata oluştu. Lütfen tekrar deneyin.');
    }
}

// Çıkış işlemi
function handleLogout() {
    localStorage.removeItem('currentUser');
    window.location.href = '/login';
}

// Kitap ekleme işlemi
async function handleAddBook(e) {
    e.preventDefault();
    if (!currentUser) {
        alert('Lütfen giriş yapın.');
        return;
    }

    const bookData = {
        title: document.getElementById('title').value,
        author: document.getElementById('author').value,
        isbn: document.getElementById('isbn').value,
        publisher: document.getElementById('publisher').value,
        publicationYear: parseInt(document.getElementById('publicationYear').value),
        quantity: parseInt(document.getElementById('quantity').value)
    };

    try {
        const response = await fetch(BOOK_SERVICE_URL + '/books', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${currentUser.token}`
            },
            body: JSON.stringify(bookData)
        });

        await handleResponse(response);
        alert('Kitap başarıyla eklendi!');
        window.location.href = '/books';
    } catch (error) {
        console.error('Kitap ekleme hatası:', error);
        alert(error.message);
    }
}

// Kitap güncelleme işlemi
async function handleEditBook(e) {
    e.preventDefault();
    if (!currentUser) {
        alert('Lütfen giriş yapın.');
        return;
    }

    const bookId = document.getElementById('bookId').value;
    const bookData = {
        title: document.getElementById('title').value,
        author: document.getElementById('author').value,
        isbn: document.getElementById('isbn').value,
        publisher: document.getElementById('publisher').value,
        publicationYear: parseInt(document.getElementById('publicationYear').value),
        quantity: parseInt(document.getElementById('quantity').value)
    };

    try {
        const response = await fetch(BOOK_SERVICE_URL + '/books/' + bookId, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${currentUser.token}`
            },
            body: JSON.stringify(bookData)
        });

        if (response.ok) {
            alert('Kitap başarıyla güncellendi!');
            window.location.href = '/books';
        } else {
            alert('Kitap güncellenirken bir hata oluştu.');
        }
    } catch (error) {
        console.error('Kitap güncelleme hatası:', error);
        alert('Bir hata oluştu. Lütfen tekrar deneyin.');
    }
}

// Arama işlemi
async function handleSearch(e) {
    const searchTerm = e.target.value.toLowerCase();
    const booksList = document.getElementById('booksList');
    if (!booksList) return;

    try {
        const response = await fetch(BOOK_SERVICE_URL + '/books?search=' + searchTerm);
        const books = await response.json();
        displayBooks(books);
    } catch (error) {
        console.error('Arama hatası:', error);
    }
}

// Kitapları görüntüleme
function displayBooks(books) {
    const booksList = document.getElementById('booksList');
    if (!booksList) return;

    booksList.innerHTML = books.map(book => `
        <div class="book-card">
            <h3>${book.title}</h3>
            <p>Yazar: ${book.author}</p>
            <p>ISBN: ${book.isbn}</p>
            <p>Yayınevi: ${book.publisher}</p>
            <p>Yayın Yılı: ${book.publicationYear}</p>
            <p>Stok: ${book.quantity}</p>
            ${currentUser ? `
                <button onclick="borrowBook('${book.id}')" class="btn btn-primary">Ödünç Al</button>
                ${currentUser.isAdmin ? `
                    <button onclick="editBook('${book.id}')" class="btn btn-secondary">Düzenle</button>
                ` : ''}
            ` : ''}
        </div>
    `).join('');
}

// Kitap ödünç alma
async function borrowBook(bookId) {
    if (!currentUser) {
        alert('Lütfen giriş yapın.');
        return;
    }

    try {
        const response = await fetch(LOAN_SERVICE_URL, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${currentUser.token}`
            },
            body: JSON.stringify({ bookId })
        });

        if (response.ok) {
            alert('Kitap başarıyla ödünç alındı!');
            loadPageContent();
        } else {
            const error = await response.json();
            alert(error.message || 'Kitap ödünç alınırken bir hata oluştu.');
        }
    } catch (error) {
        console.error('Kitap ödünç alma hatası:', error);
        alert('Bir hata oluştu. Lütfen tekrar deneyin.');
    }
}

// Kitap düzenleme sayfasına yönlendirme
function editBook(bookId) {
    window.location.href = `/edit-book?id=${bookId}`;
}

// API isteklerinde kullanılacak yardımcı fonksiyon
function getAuthHeaders() {
    const currentUser = JSON.parse(localStorage.getItem('currentUser'));
    const headers = {
        'Content-Type': 'application/json'
    };
    if (currentUser && currentUser.token) {
        headers['Authorization'] = `Bearer ${currentUser.token}`;
    }
    return headers;
}

// Sayfa içeriğini yükleme
async function loadPageContent() {
    if (!currentUser) {
        // Giriş yapılmamışsa, giriş/kayıt sayfaları dışındaki sayfalara erişimi engelle
        if (!['/login', '/register', '/'].includes(window.location.pathname)) {
            window.location.href = '/login';
        }
        return;
    }

    // Kitaplar sayfası
    if (window.location.pathname.includes('/books')) {
        try {
            const response = await fetch(BOOK_SERVICE_URL + '/books', {
                headers: getAuthHeaders()
            });
            const books = await response.json();
            displayBooks(books);
        } catch (error) {
            console.error('Kitapları yükleme hatası:', error);
        }
    }

    // Kitaplarım sayfası
    if (window.location.pathname.includes('/my-books')) {
        try {
            const response = await fetch(USER_SERVICE_URL + '/users/books', {
                headers: getAuthHeaders()
            });
            const books = await response.json();
            displayBooks(books);
        } catch (error) {
            console.error('Kitaplarımı yükleme hatası:', error);
        }
    }

    // Bildirimler sayfası
    if (window.location.pathname.includes('/notifications')) {
        try {
            const response = await fetch(NOTIFICATION_SERVICE_URL, {
                headers: getAuthHeaders()
            });
            const notifications = await response.json();
            displayNotifications(notifications);
        } catch (error) {
            console.error('Bildirimleri yükleme hatası:', error);
        }
    }
}

// Bildirimleri görüntüleme
function displayNotifications(notifications) {
    const notificationsList = document.getElementById('notificationsList');
    if (!notificationsList) return;

    notificationsList.innerHTML = notifications.map(notification => `
        <div class="notification-item ${notification.read ? '' : 'unread'}">
            <p>${notification.message}</p>
            <small>${new Date(notification.createdAt).toLocaleString()}</small>
        </div>
    `).join('');
} 