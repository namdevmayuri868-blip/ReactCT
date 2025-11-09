//Fetch Shloka of the Day from API or JSON
// async function fetchShloka() {
//     try {
//         // Replace with your API URL
//         const response = await fetch('https://bhagavadgita.io/api/v1/verses/random?api_key=YOUR_API_KEY');
//         const data = await response.json();

//         // Update DOM with fetched data
//         document.getElementById('shloka-text').innerText = `"${data.text}"`;
//         document.getElementById('shloka-ref').innerText = `- Chapter ${data.chapter_number}, Verse ${data.verse_number}`;
//     } catch (error) {
//         console.error("Error fetching Shloka:", error);
//         document.getElementById('shloka-text').innerText = "Unable to load Shloka.";
//     }
// }

// // Scroll to a specific section (e.g., Domains)
// function scrollToSection(sectionId) {
//     const section = document.getElementById(sectionId);
//     if (section) {
//         section.scrollIntoView({ behavior: 'smooth' });
//     }
// }

// // Open the "Get Started" form
// function openForm() {
//     alert('Form functionality to be added.');
// }

// // Load Shloka on Page Load
// window.onload = fetchShloka;
document.addEventListener("DOMContentLoaded", () => {
    fetchRandomShloka();
    populateChapters();
});

const shlokas = [
    { text: "धर्मक्षेत्रे कुरुक्षेत्रे...", ref: "BG 1.1" },
    { text: "कर्मण्येवाधिकारस्ते...", ref: "BG 2.47" },
    { text: "योगस्थः कुरु कर्माणि...", ref: "BG 2.48" }
];

function fetchRandomShloka() {
    const randomIndex = Math.floor(Math.random() * shlokas.length);
    document.getElementById("shloka-text").innerText = shlokas[randomIndex].text;
    document.getElementById("shloka-ref").innerText = shlokas[randomIndex].ref;
}

function populateChapters() {
    const chapters = [
        "Chapter 1: Arjuna Visada Yoga",
        "Chapter 2: Sankhya Yoga",
        "Chapter 3: Karma Yoga"
    ];
    const chapterList = document.getElementById("chapter-list");
    chapters.forEach((chapter) => {
        const chapterDiv = document.createElement("div");
        chapterDiv.innerText = chapter;
        chapterList.appendChild(chapterDiv);
    });
}
