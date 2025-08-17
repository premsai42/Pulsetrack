let stompClient = null;

function connect() {
    const socket = new SockJS('/ws');
    stompClient = Stomp.over(socket);
    stompClient.connect({}, function (frame) {
        console.log('Connected: ' + frame);
        stompClient.subscribe('/topic/health', function (healthCheckResult) {
            showHealthStatus(JSON.parse(healthCheckResult.body));
        });
    });
}

function addWebsite() {
    const url = document.getElementById('url').value;
    fetch('/api/health/check', {
        method: 'POST',
        headers: {
            'Content-Type': 'text/plain',
        },
        body: url,
    })
    .then(response => {
        if (!response.ok) {
            console.error('Failed to add website for checking');
        }
        document.getElementById('url').value = '';
    })
    .catch(error => console.error('Error:', error));
}


function showHealthStatus(result) {
    const healthStatus = document.getElementById('health-status');
    let row = document.getElementById(`row-${result.url.replace(/[^a-zA-Z0-9]/g, '')}`);

    if (row) {
        // Update existing row
        row.cells[1].innerHTML = getStatusBadge(result.status);
        row.cells[2].textContent = new Date(result.timestamp).toLocaleString();
    } else {
        // Add new row
        row = healthStatus.insertRow(0);
        row.id = `row-${result.url.replace(/[^a-zA-Z0-9]/g, '')}`;
        const cell1 = row.insertCell(0);
        const cell2 = row.insertCell(1);
        const cell3 = row.insertCell(2);
        cell1.textContent = result.url;
        cell2.innerHTML = getStatusBadge(result.status);
        cell3.textContent = new Date(result.timestamp).toLocaleString();
    }
}

function getStatusBadge(status) {
    if (status === 'UP') {
        return `<span class="px-2 inline-flex text-xs leading-5 font-semibold rounded-full bg-green-100 text-green-800">UP</span>`;
    } else {
        return `<span class="px-2 inline-flex text-xs leading-5 font-semibold rounded-full bg-red-100 text-red-800">DOWN</span>`;
    }
}


document.addEventListener('DOMContentLoaded', (event) => {
    connect();
    document.getElementById('add-website').addEventListener('click', addWebsite);
});
