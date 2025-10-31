let username = null;

function setUser() {
  const nameInput = document.getElementById('username');
  if (nameInput.value.trim() === '') {
    alert('Debes ingresar un nombre');
    return;
  }

  username = nameInput.value.trim();
  nameInput.disabled = true;
  document.querySelector('button[onclick="setUser()"]').disabled = true;

  document.getElementById('chat').classList.remove('hidden');
  document.querySelector('.input-area').classList.remove('hidden');

  loadMessages();
  setInterval(loadMessages, 1000);
}

async function sendMessage() {
  if (!username) {
    alert('Primero ingresa tu nombre');
    return;
  }

  const text = document.getElementById('message').value.trim();
  if (text === '') return;

  await fetch('/send', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ username, text })
  });

  document.getElementById('message').value = '';
}

async function loadMessages() {
  const res = await fetch('/messages');
  const messages = await res.json();
  const chat = document.getElementById('chat');
  chat.innerHTML = '';

  messages.forEach(m => {
    const div = document.createElement('div');
    div.classList.add('message');

    if (m.startsWith(username + ':')) {
      div.classList.add('you');
      div.textContent = m.replace(username + ':', 'Tú:');
    } else {
      div.classList.add('other');
      div.textContent = m;
    }

    chat.appendChild(div);
  });

  chat.scrollTop = chat.scrollHeight;
}
