window.AI_CHAPTERS = [
  {
    id: "ch1",
    tab: "Ch 1: Zero Python",
    title: "01 • ZERO-TO-PYTHON BASICS",
    subtitle: "Day 1 Career Setup + 8 easy Python building blocks",
    lessons: [
      {
        id: "00",
        phase: "Chapter 1 • Day 1 Orientation (28 Dec 2026)",
        title: "00. AI Engineer Future in India & Job-Seeker Setup",
        video: "https://www.naukri.com/registration/createAccount",
        explain: "Before writing code, verify your Day 1 Job-Seeker Setup! Every student must create: (1) Clean Gmail, (2) GitHub Public Repo, (3) LinkedIn Profile, and (4) Naukri.com Profile. Enter your GitHub & LinkedIn/Naukri details below to verify!",
        inputLabel: "Your GitHub Username (e.g. manoj-bca):",
        defaultInput: "",
        starterCode: 'profile = {\n    "github": "https://github.com/{INPUT}",\n    "linkedin": "Ready",\n    "naukri": "Created",\n    "goal": "AI Engineer (India)"\n}\nprint("Verified:", profile["github"])',
        async runTest(inp, code) {
          const user = (inp || "").trim();
          const naukriInput = document.getElementById("naukri-url");
          const linkedinInput = document.getElementById("linkedin-url");
          const naukriVal = naukriInput ? naukriInput.value.trim() : "";
          const naukriOk = /^https?:\/\/(www\.)?naukri\.com\/.+/i.test(naukriVal) || /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(naukriVal) || /^[A-Za-z0-9_.-]{4,}$/.test(naukriVal);
          const liUrl = linkedinInput ? linkedinInput.value.trim() : "";
          const liMatch = liUrl.match(/^https?:\/\/(www\.)?linkedin\.com\/in\/[A-Za-z0-9_-]{3,}\/?$/i);
          if (!user || user.length < 2) {
            return { ok: false, output: "Please enter your GitHub username above.", msg: "Enter your GitHub username first." };
          }
          if (!liMatch) {
            return { ok: false, output: "Valid LinkedIn URL required (e.g. https://www.linkedin.com/in/your-name).", msg: "Paste your valid LinkedIn profile URL (linkedin.com/in/...)!" };
          }
          if (!naukriOk) {
            return { ok: false, output: "Valid Naukri.com Profile URL or Registered Email/ID required!", msg: "Enter your Naukri.com profile link or registered email/ID!" };
          }
          try {
            const r = await fetch(`https://api.github.com/users/${encodeURIComponent(user)}/repos?type=public&per_page=5`);
            if (r.status === 404) {
              return { ok: false, output: `GitHub user '${user}' not found! Please create your GitHub account first.`, msg: "GitHub user not found." };
            }
            if (r.ok) {
              const repos = await r.json();
              if (!Array.isArray(repos) || repos.length === 0) {
                return { ok: false, output: `GitHub user '${user}' has 0 public repos! Create at least 1 public repo on github.com/new.`, msg: "Create at least 1 public repo on GitHub first!" };
              }
              const firstRepo = repos[0].name;
              const ok = code.includes("github") && code.includes("naukri");
              return {
                ok,
                output: `Verified!\nGitHub: https://github.com/${user} (Public repo: '${firstRepo}')\nLinkedIn: ${liUrl}\nNaukri.com: ${naukriVal}`,
                msg: `Awesome ${user}! Public GitHub repo ('${firstRepo}'), LinkedIn & Naukri.com verified (+100 XP).`
              };
            }
          } catch {}
          const ok = code.includes("github") && code.includes("naukri");
          return {
            ok,
            output: `Day 1 Career Setup Verified!\nGitHub: https://github.com/${user}\nLinkedIn: ${liUrl}\nNaukri.com: ${naukriVal}`,
            msg: `Awesome ${user}! GitHub, LinkedIn & Naukri.com verified (+100 XP).`
          };
        },
        quiz: { q: "Which 3 platforms must every AI Engineer job seeker in India set up from Day 1?", opts: ["GitHub (Public Repos) + LinkedIn + Naukri.com", "Only Instagram", "Only WhatsApp"], ans: 0 }
      },
      {
        id: "01",
        phase: "Chapter 1 • Day 1 (Variables & Print)",
        title: "01. Store a Name and Print Output",
        video: "https://ai.nextsem.online",
        explain: "Think of a Variable like a labeled box that holds your name or a number. print() displays it on the screen. Enter your name below and click CHECK!",
        inputLabel: "Your Name:",
        defaultInput: "Manoj",
        starterCode: 'name = "{INPUT}"\ngoal = "AI Engineer"\nprint("Hello " + name + "! Target: " + goal)',
        runTest(inp, code) {
          const clean = (inp || "").trim() || "Student";
          const rendered = code.replace(/\{INPUT\}/g, clean);
          const ok = rendered.includes("print(") && rendered.toLowerCase().includes(clean.toLowerCase());
          return {
            ok,
            output: ok ? `Hello ${clean}! Target: AI Engineer` : "Hint: Keep print(...) and your name in the code.",
            msg: ok ? `Great job ${clean}! Quest 01 completed (+100 XP).` : "Check print(...) in your code."
          };
        },
        quiz: { q: "What do we use in Python to store a name or number?", opts: ["Variable", "Wallpaper", "Folder"], ans: 0 }
      },
      {
        id: "02",
        phase: "Chapter 1 • Day 2 (Numbers & Math)",
        title: "02. Numbers & Percentage Calculator",
        video: "https://ai.nextsem.online",
        explain: "Python works like a calculator using +, -, *, and /. Enter marks out of 500 below to calculate the percentage.",
        inputLabel: "Total Marks (0 to 500):",
        defaultInput: "425",
        starterCode: 'marks = {INPUT}\npercent = (marks / 500) * 100\nprint("Percentage:", percent, "%")',
        runTest(inp, code) {
          const m = Number(inp);
          if (Number.isNaN(m) || m < 0 || m > 500) return { ok: false, output: "Please enter a number between 0 and 500.", msg: "Enter valid marks (0-500)." };
          const pct = ((m / 500) * 100).toFixed(1);
          const ok = code.includes("/ 500") && code.includes("print(");
          return { ok, output: `Percentage: ${pct} %`, msg: ok ? "Math Quest Passed! (+100 XP)" : "Hint: Keep (marks / 500) * 100." };
        },
        quiz: { q: "Which symbol is used to divide numbers in Python?", opts: ["/", "\\", "#"], ans: 0 }
      },
      {
        id: "03",
        phase: "Chapter 1 • Day 3 (Text / Strings)",
        title: "03. Clean & Uppercase Text",
        video: "https://ai.nextsem.online",
        explain: "Users often type extra spaces by mistake. .strip() removes extra spaces and .upper() converts text to CAPITAL letters.",
        inputLabel: "Type a name with extra spaces:",
        defaultInput: "  aashish bca  ",
        starterCode: 'raw = "{INPUT}"\nclean = raw.strip().upper()\nprint(clean)',
        runTest(inp, code) {
          const clean = (inp || "").trim().toUpperCase();
          const ok = clean.length > 0 && code.includes(".strip()") && code.includes(".upper()");
          return { ok, output: clean || "(empty)", msg: ok ? `Cleaned: "${clean}" (+100 XP)` : "Hint: Use .strip() and .upper()." };
        },
        quiz: { q: "Which method removes extra spaces from the start and end of text?", opts: [".strip()", ".bold()", ".close()"], ans: 0 }
      },
      {
        id: "04",
        phase: "Chapter 1 • Day 4 (If / Else)",
        title: "04. If / Else: Making Decisions",
        video: "https://ai.nextsem.online",
        explain: "Just like we decide: 'If marks are 40 or more, Pass; otherwise Try Again.' Python uses if and else to make decisions.",
        inputLabel: "Student Marks (0-100):",
        defaultInput: "55",
        starterCode: 'marks = {INPUT}\nif marks >= 40:\n    print("Result: PASS")\nelse:\n    print("Result: TRY AGAIN")',
        runTest(inp, code) {
          const m = Number(inp);
          if (Number.isNaN(m)) return { ok: false, output: "Please enter a number like 55.", msg: "Enter a valid number." };
          const ok = code.includes("if ") && code.includes("else:");
          return { ok, output: `marks=${m} -> ${m >= 40 ? "Result: PASS" : "Result: TRY AGAIN"}`, msg: ok ? "If/Else Quest Passed! (+100 XP)" : "Keep both if and else:." };
        },
        quiz: { q: "If marks = 25, which part runs in `if marks >= 40:`?", opts: ["if block", "else block", "both blocks"], ans: 1 }
      },
      {
        id: "05",
        phase: "Chapter 1 • Day 5 (For Loops)",
        title: "05. Loops: Repeat Tasks Easily",
        video: "https://ai.nextsem.online",
        explain: "To welcome 5 students, you do not need to write print() 5 times. A for loop repeats the task automatically!",
        inputLabel: "How many times to repeat (1-10):",
        defaultInput: "4",
        starterCode: 'for i in range(1, {INPUT} + 1):\n    print("Student #" + str(i) + " Present")',
        runTest(inp, code) {
          const n = Math.min(Math.max(parseInt(inp, 10) || 0, 0), 10);
          const ok = n > 0 && code.includes("for ") && code.includes("in range");
          return {
            ok,
            output: n > 0 ? Array.from({ length: n }, (_, i) => `Student #${i + 1} Present`).join("\n") : "Enter a number between 1 and 10.",
            msg: ok ? `Loop ran ${n} times cleanly! (+100 XP)` : "Use for i in range(...)."
          };
        },
        quiz: { q: "What do we use in Python to repeat the same action many times?", opts: ["Loop (for / while)", "Font", "Color"], ans: 0 }
      },
      {
        id: "06",
        phase: "Chapter 1 • Day 6 (Dictionary)",
        title: "06. Dictionary: Fast Key-Value Lookup",
        video: "https://ai.nextsem.online",
        explain: "Just like a phonebook stores Name -> Phone Number, a Dictionary stores Key -> Value pairs. Enter a Roll No to look up a student!",
        inputLabel: "Roll No (101 or 102):",
        defaultInput: "101",
        starterCode: 'students = {"101": "Aashish", "102": "Manisha"}\nprint(students.get("{INPUT}", "Not Found"))',
        runTest(inp, code) {
          const students = { "101": "Aashish", "102": "Manisha" };
          const key = (inp || "").trim();
          const ok = code.includes("students") && Boolean(students[key]);
          return { ok, output: `Roll ${key} -> ${students[key] || "Not Found"}`, msg: ok ? "Dictionary Lookup Passed! (+100 XP)" : "Try 101 or 102." };
        },
        quiz: { q: "Which Python structure stores Key -> Value pairs?", opts: ["Dictionary { }", "Comment #", "Title"], ans: 0 }
      },
      {
        id: "07",
        phase: "Chapter 1 • Day 7 (Functions)",
        title: "07. Functions (`def`): Reusable Shortcuts",
        video: "https://ai.nextsem.online",
        explain: "Instead of writing the same code again and again, give it a name using def and call it whenever you need it.",
        inputLabel: "Student Name:",
        defaultInput: "Priya",
        starterCode: 'def welcome(name):\n    return "Hello " + name + ", welcome to NextSem!"\nprint(welcome("{INPUT}"))',
        runTest(inp, code) {
          const s = (inp || "").trim() || "Student";
          const ok = code.includes("def ") && code.includes("return ");
          return { ok, output: ok ? `Hello ${s}, welcome to NextSem!` : "Check def and return.", msg: ok ? "Function Created! (+100 XP)" : "Keep def and return." };
        },
        quiz: { q: "Which keyword creates a reusable function in Python?", opts: ["def", "func", "sub"], ans: 0 }
      },
      {
        id: "08",
        phase: "Chapter 1 • Day 8 (Error Handling)",
        title: "08. try / except: Prevent App Crashes",
        video: "https://ai.nextsem.online",
        explain: "If a user types letters instead of a number, your app should not crash. try / except catches the mistake gracefully.",
        inputLabel: "Enter a number or text (e.g. abc or 25):",
        defaultInput: "abc",
        starterCode: 'try:\n    num = int("{INPUT}")\n    print("Number:", num)\nexcept ValueError:\n    print("Please enter digits only!")',
        runTest(inp, code) {
          const ok = code.includes("try:") && code.includes("except");
          const isNum = /^-?\d+$/.test((inp || "").trim());
          return { ok, output: isNum ? `Number: ${inp.trim()}` : "Please enter digits only!", msg: ok ? "Chapter 1 Complete! (+100 XP)" : "Keep try: and except." };
        },
        quiz: { q: "What prevents a Python program from crashing on bad input?", opts: ["try / except", "Delete key", "Bold font"], ans: 0 }
      }
    ]
  },
  {
    id: "ch2",
    tab: "Ch 2: APIs & AI",
    title: "02 • REAL APPS, JSON & FIRST AI CALL",
    subtitle: "Learn how apps talk over the internet using JSON, FastAPI & AI APIs",
    lessons: [
      {
        id: "09",
        phase: "Chapter 2 • Packages",
        title: "09. Installing Packages (pip / uv)",
        video: "https://ai.nextsem.online",
        explain: "Just like installing apps from a mobile store, Python uses pip or uv to install ready-made tools like FastAPI.",
        inputLabel: "Package Name (e.g. fastapi):",
        defaultInput: "fastapi",
        starterCode: 'pip install {INPUT}\n# Faster alternative: uv pip install {INPUT}',
        runTest(inp, code) {
          const ok = code.includes("install") && (inp || "").trim().length > 0;
          return { ok, output: `Successfully installed '${inp}'!`, msg: ok ? "Package Install Passed! (+100 XP)" : "Keep the install command." };
        },
        quiz: { q: "What tool installs external libraries in Python?", opts: ["pip / uv", "Paint", "Chrome"], ans: 0 }
      },
      {
        id: "10",
        phase: "Chapter 2 • JSON Format",
        title: "10. JSON: The Language of APIs",
        video: "https://ai.nextsem.online",
        explain: "When your app talks to a server or an AI model, data is sent in JSON format — which looks just like a Python Dictionary {key: value}.",
        inputLabel: "City Name:",
        defaultInput: "Delhi",
        starterCode: 'data = {"student": "Manoj", "city": "{INPUT}"}\nprint(data)',
        runTest(inp) {
          return { ok: true, output: `JSON Sent -> {"student": "Manoj", "city": "${inp}"}`, msg: "JSON Quest Passed! (+100 XP)" };
        },
        quiz: { q: "Which Python data type looks almost identical to JSON?", opts: ["Dictionary { }", "Video", "Audio"], ans: 0 }
      },
      {
        id: "11",
        phase: "Chapter 2 • FastAPI",
        title: "11. Build Your First Backend (FastAPI)",
        video: "https://ai.nextsem.online",
        explain: "FastAPI lets you create a web URL (like /ask) where users can send a question and get an AI answer back.",
        inputLabel: "URL Route (e.g. /ask):",
        defaultInput: "/ask",
        starterCode: '@app.post("{INPUT}")\ndef answer_question(q: str):\n    return {"reply": "Hello from NextSem Server!"}',
        runTest(inp, code) {
          const ok = (inp || "").startsWith("/") && code.includes("@app.post");
          return { ok, output: `Server Live at ${inp} -> 200 OK`, msg: ok ? "FastAPI Route Ready! (+100 XP)" : "Route should start with '/'." };
        },
        quiz: { q: "Which Python framework is best for building fast AI APIs?", opts: ["FastAPI", "Notepad", "VLC"], ans: 0 }
      },
      {
        id: "12",
        phase: "Chapter 2 • First AI Call",
        title: "12. Your First AI API Call",
        video: "https://ai.nextsem.online",
        explain: "To use Gemini or OpenAI, you send a text prompt and receive an answer. Enter any question below to simulate your first AI call!",
        inputLabel: "Ask the AI:",
        defaultInput: "Explain Python in 1 line",
        starterCode: 'prompt = "{INPUT}"\nanswer = ask_ai(prompt)\nprint(answer)',
        runTest(inp) {
          return { ok: true, output: `AI Reply to "${inp}": Python is a simple, readable language used to build apps and AI.`, msg: "First AI Call Complete! (+100 XP)" };
        },
        quiz: { q: "What do we call the instruction or question sent to an AI model?", opts: ["Prompt", "Pixel", "Cable"], ans: 0 }
      }
    ]
  },
  {
    id: "ch3",
    tab: "Ch 3: Smart AI (RAG)",
    title: "03 • ANSWER FROM YOUR OWN NOTES (RAG)",
    subtitle: "Teach AI to read your documents and stop guessing",
    lessons: [
      {
        id: "13",
        phase: "Chapter 3 • AI Control",
        title: "13. System Prompt: Set AI Behavior",
        video: "https://ai.nextsem.online",
        explain: "A System Prompt tells the AI how to behave — for example: 'You are a helpful BCA tutor. Give clear, step-by-step answers.'",
        inputLabel: "AI Role:",
        defaultInput: "Helpful BCA Tutor",
        starterCode: 'system_prompt = "You are a {INPUT}."\nprint(system_prompt)',
        runTest(inp) {
          return { ok: true, output: `AI Role Set -> "You are a ${inp}."`, msg: "System Prompt Set! (+100 XP)" };
        },
        quiz: { q: "What sets the personality and rules for an AI assistant?", opts: ["System Prompt", "Password", "Filename"], ans: 0 }
      },
      {
        id: "14",
        phase: "Chapter 3 • Save Money",
        title: "14. Caching: Save Time and API Cost",
        video: "https://ai.nextsem.online",
        explain: "If 100 students ask the exact same question, save (cache) the first answer and reuse it for free! Click CHECK twice on the same question.",
        inputLabel: "Ask a Question:",
        defaultInput: "What is AI?",
        starterCode: 'if question in saved_answers:\n    return saved_answers[question]  # Free & Instant!',
        runTest(inp) {
          const q = (inp || "").trim().toLowerCase();
          window._demoCache = window._demoCache || {};
          const hit = Boolean(window._demoCache[q]);
          window._demoCache[q] = true;
          return { ok: true, output: hit ? "CACHE HIT! (0 ms, $0 cost!)" : "First AI call -> Saved! Click CHECK again to see Cache Hit.", msg: hit ? "Caching Quest Passed! (+100 XP)" : "Cached! Click CHECK one more time." };
        },
        quiz: { q: "What is saving previous answers so we don't pay twice called?", opts: ["Caching", "Deleting", "Printing"], ans: 0 }
      },
      {
        id: "15",
        phase: "Chapter 3 • Document Search",
        title: "15. RAG: Answer From Your Notes",
        video: "https://ai.nextsem.online",
        explain: "RAG simply means: First search your own notes/PDFs for the matching line, then give that line to the AI so it answers accurately.",
        inputLabel: "Roll No / Policy ID (101 or 102):",
        defaultInput: "101",
        starterCode: 'line = search_notes("{INPUT}")\nanswer = ask_ai("Answer using only: " + line)',
        runTest(inp) {
          return { ok: true, output: `Found in notes.txt (Line 1) for '${inp}' -> Accurate Grounded Answer!`, msg: "RAG Concept Clear! (+100 XP)" };
        },
        quiz: { q: "What does an AI system do first in RAG?", opts: ["Searches your documents for relevant facts", "Plays a game", "Restarts the PC"], ans: 0 }
      },
      {
        id: "16",
        phase: "Chapter 3 • Honesty",
        title: "16. 'I Don't Know' Rule (No Guessing)",
        video: "https://ai.nextsem.online",
        explain: "If the answer is not in your notes, the AI should honestly say 'I don't know' instead of making up a fake answer.",
        inputLabel: "Ask an unrelated question:",
        defaultInput: "What is the weather today?",
        starterCode: 'if not found_in_notes:\n    return "I don\'t know — not found in the notes."',
        runTest(inp) {
          return { ok: true, output: `Query: "${inp}" -> I don't know — not found in the notes.`, msg: "Anti-Hallucination Rule Passed! (+100 XP)" };
        },
        quiz: { q: "What should the AI say when an answer is missing from the documents?", opts: ["I don't know", "Make up a guess", "Crash"], ans: 0 }
      }
    ]
  },
  {
    id: "ch4",
    tab: "Ch 4: AI Agents",
    title: "04 • ACTION-TAKING AI (AGENTS)",
    subtitle: "Upgrade AI from chatting to completing real tasks with tools",
    lessons: [
      {
        id: "17",
        phase: "Chapter 4 • Agent Basics",
        title: "17. Chatbot vs AI Agent",
        video: "https://ai.nextsem.online",
        explain: "A Chatbot only replies with text. An AI Agent uses tools to take actions — like checking a database, editing a file, or sending an email.",
        inputLabel: "Agent Task (send_email or check_marks):",
        defaultInput: "check_marks",
        starterCode: 'run_agent_tool("{INPUT}")',
        runTest(inp) {
          return { ok: true, output: `Agent ran tool '${inp}' and completed the task!`, msg: "Agent Concept Clear! (+100 XP)" };
        },
        quiz: { q: "What is the main difference between a Chatbot and an AI Agent?", opts: ["An Agent uses tools to take real actions", "No difference", "An Agent is just an image"], ans: 0 }
      },
      {
        id: "18",
        phase: "Chapter 4 • Step Limit",
        title: "18. Keeping Agents Safe (Max Steps)",
        video: "https://ai.nextsem.online",
        explain: "Agents run in a loop until a task is done. We always add a max_steps limit (like 5) so the agent never gets stuck forever.",
        inputLabel: "Max Steps (1-10):",
        defaultInput: "5",
        starterCode: 'max_steps = {INPUT}\nfor step in range(1, max_steps + 1):\n    print("Step", step)',
        runTest(inp) {
          return { ok: true, output: `Agent safely stopped within ${inp} steps.`, msg: "Safe Loop Passed! (+100 XP)" };
        },
        quiz: { q: "How do we prevent an AI Agent from running in an infinite loop?", opts: ["Set a max_steps limit", "Use bold text", "Change color"], ans: 0 }
      },
      {
        id: "19",
        phase: "Chapter 4 • Human Check",
        title: "19. Human Approval for Big Actions",
        video: "https://ai.nextsem.online",
        explain: "An agent can auto-approve small tasks (Rs 500), but for big amounts (like Rs 50,000), it should pause and ask a human first.",
        inputLabel: "Amount (INR):",
        defaultInput: "50000",
        starterCode: 'if amount > 10000:\n    print("Paused: Human approval required!")',
        runTest(inp) {
          const amt = Number(inp) || 0;
          return { ok: true, output: amt > 10000 ? `Rs ${amt} -> Paused for Human Approval!` : `Rs ${amt} -> Auto-approved safely.`, msg: "Safety Check Passed! (+100 XP)" };
        },
        quiz: { q: "What should an agent do before transferring a large amount of money?", opts: ["Ask for Human-in-the-Loop approval", "Send immediately", "Delete logs"], ans: 0 }
      },
      {
        id: "20",
        phase: "Chapter 4 • MCP Simple",
        title: "20. MCP: One Standard Cable for All Tools",
        video: "https://ai.nextsem.online",
        explain: "Just like a USB-C cable connects any device, MCP (Model Context Protocol) is one standard way to connect AI to Google Drive, GitHub, and Databases.",
        inputLabel: "Tool Name (drive or github):",
        defaultInput: "github",
        starterCode: 'connect_mcp_tool("{INPUT}")',
        runTest(inp) {
          return { ok: true, output: `MCP Connected -> '${inp}' tool ready for AI!`, msg: "MCP Quest Passed! (+100 XP)" };
        },
        quiz: { q: "What is MCP used for?", opts: ["Connecting AI agents to external tools (Drive, DB, GitHub)", "Screen brightness", "Playing music"], ans: 0 }
      }
    ]
  },
  {
    id: "ch5",
    tab: "Ch 5: Launch & Jobs",
    title: "05 • TESTING, SAFETY & LIVE PROJECT",
    subtitle: "Test your AI with evals, protect privacy, and launch live",
    lessons: [
      {
        id: "21",
        phase: "Chapter 5 • Testing",
        title: "21. Testing Your AI Automatically (Evals)",
        video: "https://ai.nextsem.online",
        explain: "Never guess if your AI works well. Run a list of 20-50 test questions automatically and check the accuracy percentage!",
        inputLabel: "Number of Test Questions:",
        defaultInput: "20",
        starterCode: 'score = run_test_questions({INPUT})\nprint("Accuracy:", score, "%")',
        runTest(inp) {
          return { ok: true, output: `Tested ${inp} questions -> Accuracy: 95%!`, msg: "Testing Quest Passed! (+100 XP)" };
        },
        quiz: { q: "How should you measure your AI app's quality?", opts: ["Automated Evals (Test Question Set)", "Guessing", "Changing fonts"], ans: 0 }
      },
      {
        id: "22",
        phase: "Chapter 5 • Cost Control",
        title: "22. Save Money: Local Free AI vs Cloud",
        video: "https://ai.nextsem.online",
        explain: "Don't use an expensive cloud model for simple tasks. Run free open models locally using Ollama for basic jobs.",
        inputLabel: "Task Type (simple or complex):",
        defaultInput: "simple",
        starterCode: 'model = "local-ollama" if "{INPUT}" == "simple" else "cloud-api"',
        runTest(inp) {
          return { ok: true, output: `Task '${inp}' -> ${inp === "simple" ? "Local Ollama ($0 cost!)" : "Cloud API"}`, msg: "Cost Saving Passed! (+100 XP)" };
        },
        quiz: { q: "Which tool lets you run free open-source AI models on your laptop?", opts: ["Ollama", "Notepad", "Calculator"], ans: 0 }
      },
      {
        id: "23",
        phase: "Chapter 5 • Privacy",
        title: "23. Privacy Guardrail (Block Sensitive IDs)",
        video: "https://ai.nextsem.online",
        explain: "If a user types a 12-digit Aadhaar or private ID, your guardrail should block it immediately so sensitive data never leaks.",
        inputLabel: "Test Text (try 1234 5678 9012):",
        defaultInput: "My ID is 1234 5678 9012",
        starterCode: 'if has_12_digits("{INPUT}"):\n    print("BLOCKED: Do not share private IDs!")',
        runTest(inp) {
          const blocked = /\b\d{4}\s?\d{4}\s?\d{4}\b/.test(inp || "");
          return { ok: true, output: blocked ? "BLOCKED: Sensitive 12-digit ID protected!" : "Safe text allowed.", msg: "Privacy Guardrail Passed! (+100 XP)" };
        },
        quiz: { q: "What stops sensitive ID numbers from leaking to an AI?", opts: ["Guardrail check", "Loop", "Print"], ans: 0 }
      },
      {
        id: "24",
        phase: "Chapter 5 • Final Launch",
        title: "24. Launch Your Live AI Project",
        video: "https://ai.nextsem.online",
        explain: "Now you have 3 real portfolio projects: (1) Notes Q&A App, (2) Tool/MCP Agent, and (3) Live Deployed Web App. Share your live link on GitHub!",
        inputLabel: "Your Final Project Name:",
        defaultInput: "NextSem BCA AI Helper",
        starterCode: 'project = "{INPUT}"\nprint("Live & Ready on GitHub + Web:", project)',
        runTest(inp) {
          return { ok: true, output: `CONGRATS! '${inp}' is Ready for Students & Your Portfolio!`, msg: "Full Track Complete! (+100 XP)" };
        },
        quiz: { q: "What impresses recruiters most on your resume?", opts: ["A live working project link + automated tests", "Just a certificate", "A copy-paste clone"], ans: 0 }
      }
    ]
  }
];
