// API Base URL
const API_BASE_URL = '/api/sessions';

// Utility function to show messages
function showMessage(message, type = 'success') {
    const messageEl = document.getElementById('message');
    messageEl.textContent = message;
    messageEl.className = `message ${type} show`;
    setTimeout(() => {
        messageEl.classList.remove('show');
    }, 5000);
}

// Create a new session
async function createSession() {
    const sessionName = document.getElementById('sessionName').value.trim();
    const sessionUrl = document.getElementById('sessionUrl').value.trim();
    const description = document.getElementById('description').value.trim();

    if (!sessionName || !sessionUrl) {
        showMessage('Please fill in all required fields', 'error');
        return;
    }

    try {
        const response = await fetch(API_BASE_URL, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                sessionName: sessionName,
                sessionUrl: sessionUrl,
                description: description
            })
        });

        if (response.ok) {
            showMessage('Session created successfully!', 'success');
            document.getElementById('sessionName').value = '';
            document.getElementById('sessionUrl').value = '';
            document.getElementById('description').value = '';
            loadAllSessions();
        } else {
            showMessage('Failed to create session', 'error');
        }
    } catch (error) {
        console.error('Error:', error);
        showMessage('Error creating session: ' + error.message, 'error');
    }
}

// Load all sessions
async function loadAllSessions() {
    try {
        const response = await fetch(API_BASE_URL);
        const sessions = await response.json();
        displaySessions(sessions);
    } catch (error) {
        console.error('Error:', error);
        showMessage('Error loading sessions: ' + error.message, 'error');
    }
}

// Display sessions in the UI
function displaySessions(sessions) {
    const sessionList = document.getElementById('sessionList');

    if (!sessions || sessions.length === 0) {
        sessionList.innerHTML = '<p>No sessions found</p>';
        return;
    }

    sessionList.innerHTML = sessions.map(session => `
        <div class="session-card">
            <h3>${escapeHtml(session.sessionName)}</h3>
            <span class="status-badge status-${session.status.toLowerCase()}">
                ${session.status}
            </span>
            <p><strong>URL:</strong> <a href="${escapeHtml(session.sessionUrl)}" target="_blank">${escapeHtml(session.sessionUrl)}</a></p>
            <p><strong>Participants:</strong> ${session.participantCount}</p>
            <p><strong>Start Time:</strong> ${new Date(session.startTime).toLocaleString()}</p>
            ${session.description ? `<p><strong>Description:</strong> ${escapeHtml(session.description)}</p>` : ''}
            <div class="session-actions">
                <button onclick="updateParticipants(${session.id})">Update Participants</button>
                ${session.status === 'ACTIVE' ? `<button onclick="endSession(${session.id})" class="danger">End Session</button>` : ''}
                <button onclick="deleteSession(${session.id})" class="danger">Delete</button>
            </div>
        </div>
    `).join('');
}

// Update participant count
async function updateParticipants(sessionId) {
    const count = prompt('Enter new participant count:');
    if (count === null) return;

    if (isNaN(count) || count < 0) {
        showMessage('Please enter a valid number', 'error');
        return;
    }

    try {
        const response = await fetch(`${API_BASE_URL}/${sessionId}`, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                participantCount: parseInt(count)
            })
        });

        if (response.ok) {
            showMessage('Participant count updated!', 'success');
            loadAllSessions();
        } else {
            showMessage('Failed to update participant count', 'error');
        }
    } catch (error) {
        console.error('Error:', error);
        showMessage('Error updating participant count: ' + error.message, 'error');
    }
}

// End a session
async function endSession(sessionId) {
    if (!confirm('Are you sure you want to end this session?')) return;

    try {
        const response = await fetch(`${API_BASE_URL}/${sessionId}/end`, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json'
            }
        });

        if (response.ok) {
            showMessage('Session ended successfully!', 'success');
            loadAllSessions();
        } else {
            showMessage('Failed to end session', 'error');
        }
    } catch (error) {
        console.error('Error:', error);
        showMessage('Error ending session: ' + error.message, 'error');
    }
}

// Delete a session
async function deleteSession(sessionId) {
    if (!confirm('Are you sure you want to delete this session?')) return;

    try {
        const response = await fetch(`${API_BASE_URL}/${sessionId}`, {
            method: 'DELETE'
        });

        if (response.ok) {
            showMessage('Session deleted successfully!', 'success');
            loadAllSessions();
        } else {
            showMessage('Failed to delete session', 'error');
        }
    } catch (error) {
        console.error('Error:', error);
        showMessage('Error deleting session: ' + error.message, 'error');
    }
}

// Utility function to escape HTML characters
function escapeHtml(text) {
    const div = document.createElement('div');
    div.textContent = text;
    return div.innerHTML;
}

// Load sessions on page load
document.addEventListener('DOMContentLoaded', loadAllSessions);
