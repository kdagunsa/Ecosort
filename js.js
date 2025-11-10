const tips = [
    "Reduce waste by reusing containers.",
    "Segregate waste properly before disposal.",
    "Compost biodegradable materials at home.",
    "Use cloth bags instead of plastic.",
    "Recycle paper, glass, and metal products."
  ];
  
  let counts = { bio: 0, rec: 0, non: 0 };
  
  document.getElementById("classifyBtn").addEventListener("click", () => {
    const item = document.getElementById("wasteInput").value.trim().toLowerCase();
    if (!item) return alert("Please enter a waste item.");
  
    let classification = getType(item);
    document.getElementById("classification").innerText = classification;
    document.getElementById("tip").innerText = tips[Math.floor(Math.random() * tips.length)];
  
    if (classification === "Biodegradable") counts.bio++;
    if (classification === "Recyclable") counts.rec++;
    if (classification === "Non-Biodegradable") counts.non++;
  
    document.getElementById("bioCount").innerText = counts.bio;
    document.getElementById("recCount").innerText = counts.rec;
    document.getElementById("nonCount").innerText = counts.non;
  
    document.getElementById("wasteInput").value = "";
  });
  
  function getType(item) {
    const bio = ["food", "banana peel", "paper", "leaves"];
    const rec = ["plastic bottle", "can", "glass", "cardboard"];
    const non = ["styrofoam", "diaper", "battery", "rubber"];
  
    if (bio.includes(item)) return "Biodegradable";
    if (rec.includes(item)) return "Recyclable";
    if (non.includes(item)) return "Non-Biodegradable";
    return "Unknown (not in database)";
  }
  