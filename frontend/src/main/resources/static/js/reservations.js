const API_BASE_URL = 'http://localhost:8080';

async function getUserReservations() {
    try {
        const userId = localStorage.getItem('userId');
        if (!userId) {
            alert('Lütfen giriş yapın');
            return [];
        }

        const response = await fetch(`${API_BASE_URL}/api/reservations/user/${userId}`, {
            headers: {
                'Authorization': `Bearer ${localStorage.getItem('token')}`
            }
        });

        if (response.ok) {
            return await response.json();
        } else {
            throw new Error('Rezervasyonlar alınamadı');
        }
    } catch (error) {
        console.error('Rezervasyon listesi hatası:', error);
        alert('Rezervasyonlar yüklenirken bir hata oluştu.');
        return [];
    }
}

async function cancelReservation(reservationId) {
    try {
        const response = await fetch(`${API_BASE_URL}/api/reservations/${reservationId}`, {
            method: 'DELETE',
            headers: {
                'Authorization': `Bearer ${localStorage.getItem('token')}`
            }
        });

        if (response.ok) {
            alert('Rezervasyon iptal edildi!');
            loadReservations();
        } else {
            alert('Rezervasyon iptal edilemedi.');
        }
    } catch (error) {
        console.error('Rezervasyon iptal hatası:', error);
        alert('Rezervasyon iptal edilirken bir hata oluştu.');
    }
}

function displayReservations(reservations) {
    const reservationList = document.getElementById('reservationList');
    if (!reservationList) return;

    if (reservations.length === 0) {
        reservationList.innerHTML = '<p>Aktif rezervasyonunuz bulunmuyor.</p>';
        return;
    }

    reservationList.innerHTML = '';
    reservations.forEach(reservation => {
        const reservationCard = document.createElement('div');
        reservationCard.className = 'reservation-card';
        
        const statusClass = reservation.status === 'ACTIVE' ? 'active' : 'inactive';
        const statusText = reservation.status === 'ACTIVE' ? 'Aktif' : 
                          reservation.status === 'FULFILLED' ? 'Yerine Getirildi' :
                          reservation.status === 'EXPIRED' ? 'Süresi Doldu' : 'İptal Edildi';
        
        reservationCard.innerHTML = `
            <div class="reservation-info">
                <h3>${reservation.bookTitle}</h3>
                <p><strong>Yazar:</strong> ${reservation.bookAuthor}</p>
                <p><strong>Rezervasyon Tarihi:</strong> ${new Date(reservation.reservationDate).toLocaleDateString()}</p>
                <p><strong>Son Geçerlilik:</strong> ${new Date(reservation.expiryDate).toLocaleDateString()}</p>
                <p><strong>Sıra Pozisyonu:</strong> ${reservation.queuePosition || 'Belirleniyor'}</p>
                <p><strong>Durum:</strong> <span class="status ${statusClass}">${statusText}</span></p>
            </div>
            <div class="reservation-actions">
                ${reservation.status === 'ACTIVE' ? 
                    `<button onclick="cancelReservation(${reservation.id})">İptal Et</button>` : 
                    ''
                }
            </div>
        `;
        reservationList.appendChild(reservationCard);
    });
}

async function loadReservations() {
    const reservations = await getUserReservations();
    displayReservations(reservations);
}

// Sayfa yüklendiğinde rezervasyonları getir
document.addEventListener('DOMContentLoaded', loadReservations);
