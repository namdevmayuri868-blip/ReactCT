// Fetch Shloka of the Day from API
async function fetchShloka() {
    try {
        const response = await fetch('https://bhagavadgita.io/api/v1/verses/random?api_key=YOUR_API_KEY');
        const data = await response.json();
        document.getElementById('shloka-text').innerText = `"${data.text}"`;
        document.getElementById('shloka-ref').innerText = `- Chapter ${data.chapter_number}, Verse ${data.verse_number}`;
    } catch (error) {
        console.error("Error fetching Shloka:", error);
        document.getElementById('shloka-text').innerText = "Unable to load Shloka.";
    }
}

// Scroll to Section
function scrollToSection(sectionId) {
    const section = document.getElementById(sectionId);
    if (section) {
        section.scrollIntoView({ behavior: 'smooth' });
    }
}

// Open Form for "Get Started"
function openForm() {
    alert('Get Started functionality coming soon!');
}

// Load Shloka on Page Load
window.onload = fetchShloka;
