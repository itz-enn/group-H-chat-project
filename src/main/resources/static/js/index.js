// Register Form Submission
document.getElementById('register-form')?.addEventListener('submit', async function (e) {
    e.preventDefault();
    const formData = new FormData(this);

    try {
        const response = await fetch('/api/auth/register', {
            method: 'POST',
            body: formData
        });

        if (response.ok) {
            alert('Registration successful! Redirecting...');
            window.location.href = '/';
        } else {
            alert('Registration failed. Please try again.');
        }
    } catch (error) {
        console.error('Error:', error);
        alert('An error occurred. Please try again.');
    }
});

// Login Form Submission
document.getElementById('login-form')?.addEventListener('submit', async function (e) {
    e.preventDefault();
    const formData = new FormData(this);

    try {
        const response = await fetch('/api/auth/login', {
            method: 'POST',
            body: formData
        });

        if (response.ok) {
            alert('Login successful! Redirecting...');
            window.location.href = '/';
        } else {
            alert('Invalid credentials. Please try again.');
        }
    } catch (error) {
        console.error('Error:', error);
        alert('An error occurred. Please try again.');
    }
});

// Messaging - Send Message
document.getElementById('send-message')?.addEventListener('click', async function () {
    const message = document.getElementById('message-input').value.trim();

    if (!message) return;

    try {
        const response = await fetch('/api/messages/send', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ message })
        });

        if (response.ok) {
            const data = await response.json();
            const chatBox = document.getElementById('chat-box');
            const messageDiv = document.createElement('div');
            messageDiv.classList.add('sent-message');
            messageDiv.textContent = message;
            chatBox.appendChild(messageDiv);

            document.getElementById('message-input').value = '';
        }
    } catch (error) {
        console.error('Error:', error);
        alert('Failed to send message. Please try again.');
    }
});

// Load Recent Chats
async function loadRecentChats() {
    try {
        const response = await fetch('/api/messages/recent-chats');
        const chats = await response.json();

        const recentChatsDiv = document.getElementById('recent-chats');
        recentChatsDiv.innerHTML = '';

        chats.forEach(chat => {
            const chatDiv = document.createElement('div');
            chatDiv.textContent = chat.name;
            chatDiv.addEventListener('click', () => openChat(chat.id));
            recentChatsDiv.appendChild(chatDiv);
        });
    } catch (error) {
        console.error('Error loading chats:', error);
    }
}

async function openChat(chatId) {
    try {
        const response = await fetch(`/api/messages/conversation?chatId=${chatId}`);
        const messages = await response.json();

        const chatBox = document.getElementById('chat-box');
        chatBox.innerHTML = '';

        messages.forEach(msg => {
            const messageDiv = document.createElement('div');
            messageDiv.textContent = msg.content;
            messageDiv.classList.add(msg.isSentByUser ? 'sent-message' : 'received-message');
            chatBox.appendChild(messageDiv);
        });
    } catch (error) {
        console.error('Error opening chat:', error);
    }
}

// Auto-load recent chats when the main screen loads
document.addEventListener('DOMContentLoaded', () => {
    if (document.getElementById('recent-chats')) {
        loadRecentChats();
    }
});
