// On exFAT drives macOS stores file metadata in "._name" companions. React Native's CMake build
// globs *.cpp and would try to compile them, so npm runs this after every install.
const fs = require('fs');
const path = require('path');

function clean(dir) {
  for (const entry of fs.readdirSync(dir, {withFileTypes: true})) {
    const file = path.join(dir, entry.name);
    if (entry.isDirectory()) clean(file);
    // force: macOS may already have removed the companion along with its parent.
    else if (entry.name.startsWith('._')) fs.rmSync(file, {force: true});
  }
}

const modules = path.join(__dirname, '..', 'node_modules');
if (process.platform === 'darwin' && fs.existsSync(modules)) clean(modules);
