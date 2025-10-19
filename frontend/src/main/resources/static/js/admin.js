const API_BASE_URL = 'http://localhost:8080';

// Tab yönetimi
function showTab(tabName) {
    // Tüm tab içeriklerini gizle
    document.querySelectorAll('.tab-content').forEach(tab => {
        tab.classList.remove('active');
    });
    
    // Tüm tab butonlarını deaktif et
    document.querySelectorAll('.tab-button').forEach(button => {
        button.classList.remove('active');
    });
    
    // Seçilen tab'ı göster
    document.getElementById(tabName + '-tab').classList.add('active');
    
    // Seçilen butonu aktif et
    event.target.classList.add('active');
    
    // Tab'a göre veri yükle
    if (tabName === 'stats') {
        loadStats();
    } else if (tabName === 'users') {
        loadAllUsers();
    }
}

// İstatistikleri yükle
async function loadStats() {
    try {
        const response = await fetch(`${API_BASE_URL}/api/admin/stats`, {
            headers: {
                'Authorization': `Bearer ${localStorage.getItem('token')}`
            }
        });

        if (response.ok) {
            const stats = await response.json();
            displayStats(stats);
        } else {
            throw new Error('İstatistikler alınamadı');
        }
    } catch (error) {
        console.error('İstatistik yükleme hatası:', error);
        alert('İstatistikler yüklenirken bir hata oluştu.');
    }
}

function displayStats(stats) {
    const container = document.getElementById('statsContainer');
    container.innerHTML = `
        <div class="stats-grid">
            <div class="stat-card">
                <h3>Toplam Kullanıcı</h3>
                <div class="stat-number">${stats.totalUsers || 0}</div>
            </div>
            <div class="stat-card">
                <h3>Toplam Kitap</h3>
                <div class="stat-number">${stats.totalBooks || 0}</div>
            </div>
            <div class="stat-card">
                <h3>Toplam Ödünç</h3>
                <div class="stat-number">${stats.totalLoans || 0}</div>
            </div>
            <div class="stat-card">
                <h3>Aktif Ödünç</h3>
                <div class="stat-number">${stats.activeLoans || 0}</div>
            </div>
            <div class="stat-card">
                <h3>Geciken Ödünç</h3>
                <div class="stat-number">${stats.overdueLoans || 0}</div>
            </div>
            <div class="stat-card">
                <h3>Toplam Rezervasyon</h3>
                <div class="stat-number">${stats.totalReservations || 0}</div>
            </div>
            <div class="stat-card">
                <h3>Aktif Rezervasyon</h3>
                <div class="stat-number">${stats.activeReservations || 0}</div>
            </div>
        </div>
    `;
}

// Tüm kullanıcıları yükle
async function loadAllUsers() {
    try {
        const response = await fetch(`${API_BASE_URL}/api/admin/users`, {
            headers: {
                'Authorization': `Bearer ${localStorage.getItem('token')}`
            }
        });

        if (response.ok) {
            const users = await response.json();
            displayUsers(users);
        } else {
            throw new Error('Kullanıcılar alınamadı');
        }
    } catch (error) {
        console.error('Kullanıcı yükleme hatası:', error);
        alert('Kullanıcılar yüklenirken bir hata oluştu.');
    }
}

// Rol bazlı kullanıcıları yükle
async function loadUsersByRole(role) {
    try {
        const response = await fetch(`${API_BASE_URL}/api/admin/users/role/${role}`, {
            headers: {
                'Authorization': `Bearer ${localStorage.getItem('token')}`
            }
        });

        if (response.ok) {
            const users = await response.json();
            displayUsers(users);
        } else {
            throw new Error('Kullanıcılar alınamadı');
        }
    } catch (error) {
        console.error('Kullanıcı yükleme hatası:', error);
        alert('Kullanıcılar yüklenirken bir hata oluştu.');
    }
}

// Durum bazlı kullanıcıları yükle
async function loadUsersByStatus(enabled) {
    try {
        const response = await fetch(`${API_BASE_URL}/api/admin/users/status/${enabled}`, {
            headers: {
                'Authorization': `Bearer ${localStorage.getItem('token')}`
            }
        });

        if (response.ok) {
            const users = await response.json();
            displayUsers(users);
        } else {
            throw new Error('Kullanıcılar alınamadı');
        }
    } catch (error) {
        console.error('Kullanıcı yükleme hatası:', error);
        alert('Kullanıcılar yüklenirken bir hata oluştu.');
    }
}

function displayUsers(users) {
    const container = document.getElementById('usersContainer');
    if (users.length === 0) {
        container.innerHTML = '<p>Kullanıcı bulunamadı.</p>';
        return;
    }

    container.innerHTML = `
        <div class="users-table">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>E-posta</th>
                        <th>Ad</th>
                        <th>Soyad</th>
                        <th>Rol</th>
                        <th>Durum</th>
                        <th>Kayıt Tarihi</th>
                        <th>İşlemler</th>
                    </tr>
                </thead>
                <tbody>
                    ${users.map(user => `
                        <tr>
                            <td>${user.id}</td>
                            <td>${user.email}</td>
                            <td>${user.firstName || '-'}</td>
                            <td>${user.lastName || '-'}</td>
                            <td>
                                <span class="role-badge ${user.role?.toLowerCase()}">
                                    ${user.role || 'USER'}
                                </span>
                            </td>
                            <td>
                                <span class="status-badge ${user.enabled ? 'active' : 'inactive'}">
                                    ${user.enabled ? 'Aktif' : 'Pasif'}
                                </span>
                            </td>
                            <td>${user.createdAt ? new Date(user.createdAt).toLocaleDateString() : '-'}</td>
                            <td class="user-actions">
                                <button onclick="editUser(${user.id})" class="btn-edit">Düzenle</button>
                                ${user.enabled ? 
                                    `<button onclick="disableUser(${user.id})" class="btn-disable">Pasifleştir</button>` :
                                    `<button onclick="enableUser(${user.id})" class="btn-enable">Aktifleştir</button>`
                                }
                                ${user.accountNonLocked ? 
                                    `<button onclick="lockUser(${user.id})" class="btn-lock">Kilitle</button>` :
                                    `<button onclick="unlockUser(${user.id})" class="btn-unlock">Kilidi Aç</button>`
                                }
                                <button onclick="deleteUser(${user.id})" class="btn-delete">Sil</button>
                            </td>
                        </tr>
                    `).join('')}
                </tbody>
            </table>
        </div>
    `;
}

// Kullanıcı işlemleri
async function enableUser(userId) {
    try {
        const response = await fetch(`${API_BASE_URL}/api/admin/users/${userId}/enable`, {
            method: 'PUT',
            headers: {
                'Authorization': `Bearer ${localStorage.getItem('token')}`
            }
        });

        if (response.ok) {
            alert('Kullanıcı aktifleştirildi!');
            loadAllUsers();
        } else {
            alert('Kullanıcı aktifleştirilemedi.');
        }
    } catch (error) {
        console.error('Kullanıcı aktifleştirme hatası:', error);
        alert('Kullanıcı aktifleştirilirken bir hata oluştu.');
    }
}

async function disableUser(userId) {
    try {
        const response = await fetch(`${API_BASE_URL}/api/admin/users/${userId}/disable`, {
            method: 'PUT',
            headers: {
                'Authorization': `Bearer ${localStorage.getItem('token')}`
            }
        });

        if (response.ok) {
            alert('Kullanıcı pasifleştirildi!');
            loadAllUsers();
        } else {
            alert('Kullanıcı pasifleştirilemedi.');
        }
    } catch (error) {
        console.error('Kullanıcı pasifleştirme hatası:', error);
        alert('Kullanıcı pasifleştirilirken bir hata oluştu.');
    }
}

async function lockUser(userId) {
    try {
        const response = await fetch(`${API_BASE_URL}/api/admin/users/${userId}/lock`, {
            method: 'PUT',
            headers: {
                'Authorization': `Bearer ${localStorage.getItem('token')}`
            }
        });

        if (response.ok) {
            alert('Kullanıcı hesabı kilitlendi!');
            loadAllUsers();
        } else {
            alert('Kullanıcı hesabı kilitlenemedi.');
        }
    } catch (error) {
        console.error('Kullanıcı kilitleme hatası:', error);
        alert('Kullanıcı kilitleme işleminde bir hata oluştu.');
    }
}

async function unlockUser(userId) {
    try {
        const response = await fetch(`${API_BASE_URL}/api/admin/users/${userId}/unlock`, {
            method: 'PUT',
            headers: {
                'Authorization': `Bearer ${localStorage.getItem('token')}`
            }
        });

        if (response.ok) {
            alert('Kullanıcı hesabı kilidi açıldı!');
            loadAllUsers();
        } else {
            alert('Kullanıcı hesabı kilidi açılamadı.');
        }
    } catch (error) {
        console.error('Kullanıcı kilidi açma hatası:', error);
        alert('Kullanıcı kilidi açma işleminde bir hata oluştu.');
    }
}

async function deleteUser(userId) {
    if (confirm('Bu kullanıcıyı silmek istediğinizden emin misiniz?')) {
        try {
            const response = await fetch(`${API_BASE_URL}/api/admin/users/${userId}`, {
                method: 'DELETE',
                headers: {
                    'Authorization': `Bearer ${localStorage.getItem('token')}`
                }
            });

            if (response.ok) {
                alert('Kullanıcı silindi!');
                loadAllUsers();
            } else {
                alert('Kullanıcı silinemedi.');
            }
        } catch (error) {
            console.error('Kullanıcı silme hatası:', error);
            alert('Kullanıcı silinirken bir hata oluştu.');
        }
    }
}

function editUser(userId) {
    alert('Kullanıcı düzenleme özelliği yakında eklenecek!');
}

// Sayfa yüklendiğinde istatistikleri getir
document.addEventListener('DOMContentLoaded', loadStats);
