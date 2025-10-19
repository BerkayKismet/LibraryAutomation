const API_BASE_URL = 'http://localhost:8080';

async function getNotifications() {
    try {
        const response = await fetch(`${API_BASE_URL}/api/notifications`, {
            headers: {
                'Authorization': `Bearer ${localStorage.getItem('token')}`
            }
        });

        if (response.ok) {
            return await response.json();
        } else {
            throw new Error('Bildirimler alınamadı');
        }
    } catch (error) {
        console.error('Bildirim listesi hatası:', error);
        alert('Bildirimler yüklenirken bir hata oluştu.');
        return [];
    }
}

function displayNotifications(notifications) {
    const notificationList = document.getElementById('notificationList');
    if (!notificationList) return;

    notificationList.innerHTML = '';
    if (notifications.length === 0) {
        notificationList.innerHTML = '<p>Henüz bildiriminiz bulunmamaktadır.</p>';
        return;
    }

    notifications.forEach(notification => {
        const notificationItem = document.createElement('div');
        notificationItem.className = 'notification-item';
        notificationItem.innerHTML = `
            <h3>${notification.title}</h3>
            <p>${notification.message}</p>
            <small>${new Date(notification.createdAt).toLocaleString()}</small>
        `;
        notificationList.appendChild(notificationItem);
    });
}

async function loadNotifications() {
    const notifications = await getNotifications();
    displayNotifications(notifications);
}

// Sayfa yüklendiğinde bildirimleri yükle
document.addEventListener('DOMContentLoaded', () => {
    if (document.getElementById('notificationList')) {
        loadNotifications();
    }
}); 