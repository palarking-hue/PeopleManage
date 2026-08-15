// JavaScript extracted from templates/index.html
document.getElementById('addForm').addEventListener('submit', function(e) {
    e.preventDefault();
    const name = document.getElementById('name').value;
    const age = parseInt(document.getElementById('age').value);

    fetch('/add', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded'
        },
        body: new URLSearchParams({ name, age })
    }).then(response => response.text())
      .then(data => {
          alert('添加成功');
          document.getElementById('name').value = '';
          document.getElementById('age').value = '';
      });
});

document.getElementById('listBtn').addEventListener('click', function() {
    fetch('/list')
        .then(response => response.json())
        .then(persons => {
            const list = document.getElementById('personList');
            list.innerHTML = '';
            persons.forEach(person => {
                const li = document.createElement('li');
                li.textContent = `姓名: ${person.name}, 年龄: ${person.age}`;
                list.appendChild(li);
            });
        });
});

// Note: If this script is ever loaded before the DOM is ready, wrap listeners in DOMContentLoaded.

