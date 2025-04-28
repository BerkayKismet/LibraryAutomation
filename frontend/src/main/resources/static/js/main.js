// API URL'leri
const API_BASE_URL = 'http://localhost:8080/api';

// Kullanıcı işlemleri
async function loginUser(email, password) {
    try {
        const response = await fetch(`${API_BASE_URL}/auth/login`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ email, password })
        });
        const data = await response.json();
        if (response.ok) {
            localStorage.setItem('token', data.token);
            window.location.href = '/dashboard';
        } else {
            showError(data.message);
        }
    } catch (error) {
        showError('Giriş yapılırken bir hata oluştu');
    }
}

// Kitap işlemleri
async function searchBooks(query) {
    try {
        const response = await fetch(`${API_BASE_URL}/books/search?query=${query}`);
        const books = await response.json();
        displayBooks(books);
    } catch (error) {
        showError('Kitaplar aranırken bir hata oluştu');
    }
}

async function borrowBook(bookId) {
    try {
        const token = localStorage.getItem('token');
        const response = await fetch(`${API_BASE_URL}/loans/borrow`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${token}`
            },
            body: JSON.stringify({ bookId })
        });
        if (response.ok) {
            showSuccess('Kitap başarıyla ödünç alındı');
        } else {
            const error = await response.json();
            showError(error.message);
        }
    } catch (error) {
        showError('Kitap ödünç alınırken bir hata oluştu');
    }
}

// Yardımcı fonksiyonlar
function showError(message) {
    const errorDiv = document.createElement('div');
    errorDiv.className = 'alert alert-danger';
    errorDiv.textContent = message;
    document.body.appendChild(errorDiv);
    setTimeout(() => errorDiv.remove(), 3000);
}

function showSuccess(message) {
    const successDiv = document.createElement('div');
    successDiv.className = 'alert alert-success';
    successDiv.textContent = message;
    document.body.appendChild(successDiv);
    setTimeout(() => successDiv.remove(), 3000);
}

// Sayfa yüklendiğinde
document.addEventListener('DOMContentLoaded', () => {
    // Login formu
    const loginForm = document.getElementById('loginForm');
    if (loginForm) {
        loginForm.addEventListener('submit', (e) => {
            e.preventDefault();
            const email = document.getElementById('email').value;
            const password = document.getElementById('password').value;
            loginUser(email, password);
        });
    }

    // Kitap arama
    const searchForm = document.getElementById('searchForm');
    if (searchForm) {
        searchForm.addEventListener('submit', (e) => {
            e.preventDefault();
            const query = document.getElementById('searchQuery').value;
            searchBooks(query);
        });
    }
}); 