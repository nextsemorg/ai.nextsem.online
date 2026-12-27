window.AI_CHAPTERS = [
  {
    id: "ch1",
    tab: "Ch 1: Zero Python",
    title: "01 • BILKUL ZERO SE PYTHON",
    subtitle: "Bina kisi tension ke Python ke 8 basic blocks seekhein",
    lessons: [
      {
        id: "01",
        phase: "Chapter 1 • Day 1 (Variables & Print)",
        title: "01. Naam Store Karna aur Print Karna",
        video: "https://ai.nextsem.online",
        explain: "Sochiye Variable ek dabba hai jis par aapne 'name' likha aur uske andar apna naam rakh diya. print() use screen par dikhata hai. Neeche apna naam likhkar CHECK dabayein!",
        inputLabel: "Aapka Naam:",
        defaultInput: "Manoj",
        starterCode: 'name = "{INPUT}"\ngoal = "AI Engineer"\nprint("Hello " + name + "! Target: " + goal)',
        runTest(inp, code) {
          const clean = (inp || "").trim() || "Student";
          const rendered = code.replace(/\{INPUT\}/g, clean);
          const ok = rendered.includes("print(") && rendered.toLowerCase().includes(clean.toLowerCase());
          return {
            ok,
            output: ok ? `Hello ${clean}! Target: AI Engineer` : "Hint: print(...) ke andar apna naam rakhein.",
            msg: ok ? `Bahut badhiya ${clean}! Pehla step complete (+100 XP).` : "Code mein print(...) check karein."
          };
        },
        quiz: { q: "Python mein kisi naam ya number ko save karne ke liye kya banate hain?", opts: ["Variable", "Wallpaper", "Folder"], ans: 0 }
      },
      {
        id: "02",
        phase: "Chapter 1 • Day 2 (Numbers & Math)",
        title: "02. Numbers & Percentage Nikalna",
        video: "https://ai.nextsem.online",
        explain: "Python bilkul calculator ki tarah `+`, `-`, `*`, `/` karta hai. Neeche 500 mein se marks daalkar percentage nikalna dekhein.",
        inputLabel: "Total Marks (0 se 500):",
        defaultInput: "425",
        starterCode: 'marks = {INPUT}\npercent = (marks / 500) * 100\nprint("Percentage:", percent, "%")',
        runTest(inp, code) {
          const m = Number(inp);
          if (Number.isNaN(m) || m < 0 || m > 500) return { ok: false, output: "0 se 500 ke beech number daalein.", msg: "Valid marks (0-500) daalein." };
          const pct = ((m / 500) * 100).toFixed(1);
          const ok = code.includes("/ 500") && code.includes("print(");
          return { ok, output: `Percentage: ${pct} %`, msg: ok ? "Maths easy tha na! (+100 XP)" : "Hint: (marks / 500) * 100 rakhein." };
        },
        quiz: { q: "Python mein divide karne ka symbol kaunsa hai?", opts: ["/", "\\", "#"], ans: 0 }
      },
      {
        id: "03",
        phase: "Chapter 1 • Day 3 (Text / Strings)",
        title: "03. Text Clean & Capital Karna",
        video: "https://ai.nextsem.online",
        explain: "User kabhi-kabhi extra space daal deta hai. `.strip()` faltu space hatata hai aur `.upper()` sabko CAPITAL bana deta hai.",
        inputLabel: "Spaces ke saath koi naam likhein:",
        defaultInput: "  aashish bca  ",
        starterCode: 'raw = "{INPUT}"\nclean = raw.strip().upper()\nprint(clean)',
        runTest(inp, code) {
          const clean = (inp || "").trim().toUpperCase();
          const ok = clean.length > 0 && code.includes(".strip()") && code.includes(".upper()");
          return { ok, output: clean || "(empty)", msg: ok ? `Cleaned: "${clean}" (+100 XP)` : "Hint: .strip() aur .upper() rakhein." };
        },
        quiz: { q: "Aage-peeche ke extra spaces kaun hatata hai?", opts: [".strip()", ".bold()", ".close()"], ans: 0 }
      },
      {
        id: "04",
        phase: "Chapter 1 • Day 4 (If / Else)",
        title: "04. If / Else: Sahi Faisla Lena",
        video: "https://ai.nextsem.online",
        explain: "Jaise hum sochte hain: 'Agar marks 40 ya zyada hain to Pass, warna Fail'. Bilkul waise hi Python mein `if` aur `else` chalta hai.",
        inputLabel: "Student Marks (0-100):",
        defaultInput: "55",
        starterCode: 'marks = {INPUT}\nif marks >= 40:\n    print("Result: PASS")\nelse:\n    print("Result: TRY AGAIN")',
        runTest(inp, code) {
          const m = Number(inp);
          if (Number.isNaN(m)) return { ok: false, output: "Number daalein (jaise 55).", msg: "Enter a number." };
          const ok = code.includes("if ") && code.includes("else:");
          return { ok, output: `marks=${m} -> ${m >= 40 ? "Result: PASS" : "Result: TRY AGAIN"}`, msg: ok ? "If/Else samajh aa gaya! (+100 XP)" : "if aur else: rakhein." };
        },
        quiz: { q: "Agar marks = 25 ho, to `if marks >= 40:` mein kaunsa block chalega?", opts: ["if block", "else block", "dono"], ans: 1 }
      },
      {
        id: "05",
        phase: "Chapter 1 • Day 5 (For Loops)",
        title: "05. Loop: Ek Kaam Baar-Baar Karna",
        video: "https://ai.nextsem.online",
        explain: "Agar 5 students ko welcome bolna ho to 5 baar print likhne ki zaroorat nahi — `for` loop ek baar mein sab kar deta hai!",
        inputLabel: "Kitni baar chalana hai (1-10):",
        defaultInput: "4",
        starterCode: 'for i in range(1, {INPUT} + 1):\n    print("Student #" + str(i) + " Present")',
        runTest(inp, code) {
          const n = Math.min(Math.max(parseInt(inp, 10) || 0, 0), 10);
          const ok = n > 0 && code.includes("for ") && code.includes("in range");
          return {
            ok,
            output: n > 0 ? Array.from({ length: n }, (_, i) => `Student #${i + 1} Present`).join("\n") : "1-10 ke beech number daalein.",
            msg: ok ? `Loop ${n} baar cleanly chala! (+100 XP)` : "for i in range(...) use karein."
          };
        },
        quiz: { q: "Ek hi kaam baar-baar karne ke liye kya use karte hain?", opts: ["Loop (for / while)", "Font", "Color"], ans: 0 }
      },
      {
        id: "06",
        phase: "Chapter 1 • Day 6 (Dictionary)",
        title: "06. Dictionary: Phonebook / Data Table",
        video: "https://ai.nextsem.online",
        explain: "Jaise phonebook mein Naam -> Phone Number hota hai, waise hi Dictionary mein Key -> Value hoti hai. Roll No daalkar naam dhoondhein!",
        inputLabel: "Roll No (101 ya 102):",
        defaultInput: "101",
        starterCode: 'students = {"101": "Aashish", "102": "Manisha"}\nprint(students.get("{INPUT}", "Not Found"))',
        runTest(inp, code) {
          const students = { "101": "Aashish", "102": "Manisha" };
          const key = (inp || "").trim();
          const ok = code.includes("students") && Boolean(students[key]);
          return { ok, output: `Roll ${key} -> ${students[key] || "Not Found"}`, msg: ok ? "Dictionary lookup pass! (+100 XP)" : "101 ya 102 daalkar dekhein." };
        },
        quiz: { q: "Key -> Value pair store karne ke liye Python mein kya use hota hai?", opts: ["Dictionary { }", "Comment #", "Title"], ans: 0 }
      },
      {
        id: "07",
        phase: "Chapter 1 • Day 7 (Functions)",
        title: "07. Function (`def`): Apna Shortcut Banana",
        video: "https://ai.nextsem.online",
        explain: "Baar-baar ek hi code likhne se achha hai use `def` se ek naam de dein — jab chaho tab call kar lo!",
        inputLabel: "Student Name:",
        defaultInput: "Priya",
        starterCode: 'def welcome(name):\n    return "Hello " + name + ", welcome to NextSem!"\nprint(welcome("{INPUT}"))',
        runTest(inp, code) {
          const s = (inp || "").trim() || "Student";
          const ok = code.includes("def ") && code.includes("return ");
          return { ok, output: ok ? `Hello ${s}, welcome to NextSem!` : "def aur return check karein.", msg: ok ? "Function ban gaya! (+100 XP)" : "def + return zaroori hai." };
        },
        quiz: { q: "Python mein apna function kis word se start hota hai?", opts: ["def", "func", "sub"], ans: 0 }
      },
      {
        id: "08",
        phase: "Chapter 1 • Day 8 (Safety)",
        title: "08. try / except: App Crash Hone Se Bachana",
        video: "https://ai.nextsem.online",
        explain: "Agar user number ki jagah text likh de to app band nahi hona chahiye. `try / except` galti ko pyaar se sambhal leta hai.",
        inputLabel: "Number ya Text daalein (e.g. abc ya 25):",
        defaultInput: "abc",
        starterCode: 'try:\n    num = int("{INPUT}")\n    print("Number:", num)\nexcept ValueError:\n    print("Please sirf number daalein!")',
        runTest(inp, code) {
          const ok = code.includes("try:") && code.includes("except");
          const isNum = /^-?\d+$/.test((inp || "").trim());
          return { ok, output: isNum ? `Number: ${inp.trim()}` : "Please sirf number daalein!", msg: ok ? "Chapter 1 Complete! (+100 XP)" : "try: aur except rakhein." };
        },
        quiz: { q: "Galat input aane par program crash hone se kaun bachata hai?", opts: ["try / except", "Delete key", "Bold"], ans: 0 }
      }
    ]
  },
  {
    id: "ch2",
    tab: "Ch 2: APIs & AI",
    title: "02 • REAL APPS, JSON & PEHLI AI CALL",
    subtitle: "Internet par data bhejna, FastAPI aur pehli AI API call samjhein",
    lessons: [
      {
        id: "09",
        phase: "Chapter 2 • Packages",
        title: "09. Packages Install Karna (pip / uv)",
        video: "https://ai.nextsem.online",
        explain: "Jaise phone mein Play Store se apps install karte hain, Python mein `pip` ya `uv` se ready-made tools (jaise FastAPI) install karte hain.",
        inputLabel: "Package Name (e.g. fastapi):",
        defaultInput: "fastapi",
        starterCode: 'pip install {INPUT}\n# Fast alternative: uv pip install {INPUT}',
        runTest(inp, code) {
          const ok = code.includes("install") && (inp || "").trim().length > 0;
          return { ok, output: `Successfully installed '${inp}'!`, msg: ok ? "Package install samajh aa gaya! (+100 XP)" : "install command rakhein." };
        },
        quiz: { q: "Python mein naye tools/libraries kis se install karte hain?", opts: ["pip / uv", "Paint", "Chrome"], ans: 0 }
      },
      {
        id: "10",
        phase: "Chapter 2 • JSON Format",
        title: "10. JSON: AI & Websites Ki Bhasha",
        video: "https://ai.nextsem.online",
        explain: "Jab aapka app AI ya server se baat karta hai, to data JSON format mein jaata hai — jo bilkul Python Dictionary jaisa `{key: value}` hota hai.",
        inputLabel: "City Name:",
        defaultInput: "Delhi",
        starterCode: 'data = {"student": "Manoj", "city": "{INPUT}"}\nprint(data)',
        runTest(inp) {
          return { ok: true, output: `JSON Sent -> {"student": "Manoj", "city": "${inp}"}`, msg: "JSON clear ho gaya! (+100 XP)" };
        },
        quiz: { q: "JSON dikhne mein Python ki kis cheez jaisa hota hai?", opts: ["Dictionary { }", "Video", "Audio"], ans: 0 }
      },
      {
        id: "11",
        phase: "Chapter 2 • FastAPI",
        title: "11. Apna Chhota Server Banana (FastAPI)",
        video: "https://ai.nextsem.online",
        explain: "FastAPI se hum apna URL (jaise `/ask`) banate hain jahan koi bhi user sawaal bhej sake aur AI jawab wapas bheje.",
        inputLabel: "URL Route (e.g. /ask):",
        defaultInput: "/ask",
        starterCode: '@app.post("{INPUT}")\ndef answer_question(q: str):\n    return {"reply": "Hello from NextSem Server!"}',
        runTest(inp, code) {
          const ok = (inp || "").startsWith("/") && code.includes("@app.post");
          return { ok, output: `Server Live at ${inp} -> 200 OK`, msg: ok ? "Backend route ready! (+100 XP)" : "Route '/' se start karein." };
        },
        quiz: { q: "Python mein fast backend API banane ka modern tool?", opts: ["FastAPI", "Notepad", "VLC"], ans: 0 }
      },
      {
        id: "12",
        phase: "Chapter 2 • First AI Call",
        title: "12. Pehli AI Call (Prompt -> Answer)",
        video: "https://ai.nextsem.online",
        explain: "Gemini ya OpenAI ko use karne ke liye bas ek prompt bhejna hota hai — AI jawab wapas de deta hai. Neeche ek sawaal likhein!",
        inputLabel: "AI Se Kya Poochhna Hai:",
        defaultInput: "Explain Python in 1 line",
        starterCode: 'prompt = "{INPUT}"\nanswer = ask_ai(prompt)\nprint(answer)',
        runTest(inp) {
          return { ok: true, output: `AI Reply to "${inp}": Python is an easy, readable language used to build websites and AI.`, msg: "Pehli AI Call complete! (+100 XP)" };
        },
        quiz: { q: "AI ko jo instruction/sawaal hum bhejte hain use kya kehte hain?", opts: ["Prompt", "Pixel", "Cable"], ans: 0 }
      }
    ]
  },
  {
    id: "ch3",
    tab: "Ch 3: Smart AI (RAG)",
    title: "03 • APNE NOTES SE AI KO JAWAB DENA",
    subtitle: "AI ko apne PDFs/Notes padhana aur jhoot bolne se rokna",
    lessons: [
      {
        id: "13",
        phase: "Chapter 3 • AI Control",
        title: "13. System Prompt: AI Ko Role Dena",
        video: "https://ai.nextsem.online",
        explain: "System Prompt AI ko batata hai ki use kaise behave karna hai (jaise: 'Tum ek polite BCA teacher ho, sirf Hinglish mein samjhao').",
        inputLabel: "AI Ka Role:",
        defaultInput: "Polite BCA Teacher",
        starterCode: 'system_prompt = "You are a {INPUT}."\nprint(system_prompt)',
        runTest(inp) {
          return { ok: true, output: `AI Role Set -> "You are a ${inp}."`, msg: "System Prompt set! (+100 XP)" };
        },
        quiz: { q: "AI ka behaviour/tone set karne ke liye kya likhte hain?", opts: ["System Prompt", "Password", "Filename"], ans: 0 }
      },
      {
        id: "14",
        phase: "Chapter 3 • Save Money",
        title: "14. Caching: Baar-Baar Same Kharcha Bachana",
        video: "https://ai.nextsem.online",
        explain: "Agar 100 students ek hi sawaal poochhein, to AI ko 100 baar call mat karo — pehli baar ka jawab save (cache) kar lo! Same sawaal 2 baar Run karein.",
        inputLabel: "Sawaal Likhein:",
        defaultInput: "What is AI?",
        starterCode: 'if question in saved_answers:\n    return saved_answers[question]  # Free & Instant!',
        runTest(inp) {
          const q = (inp || "").trim().toLowerCase();
          window._demoCache = window._demoCache || {};
          const hit = Boolean(window._demoCache[q]);
          window._demoCache[q] = true;
          return { ok: true, output: hit ? "SAVED ANSWER (0 ms, Rs 0 cost!)" : "First time AI answered -> Saved! Dubara CHECK dabayein.", msg: hit ? "Caching samajh aa gaya! (+100 XP)" : "Saved! Ek baar aur CHECK dabayein." };
        },
        quiz: { q: "Purane jawab save karke dubara dene ko kya kehte hain?", opts: ["Caching", "Deleting", "Printing"], ans: 0 }
      },
      {
        id: "15",
        phase: "Chapter 3 • Document Search",
        title: "15. RAG: Apne Notes Dhoondh Kar Jawab Dena",
        video: "https://ai.nextsem.online",
        explain: "RAG ka matlab simple hai: Pehle apni notes/rules file mein sahi line dhoondho, phir wo line AI ko dekar jawab banwao — isse AI galat baat nahi bolta!",
        inputLabel: "Roll No / Policy ID (101 ya 102):",
        defaultInput: "101",
        starterCode: 'line = search_notes("{INPUT}")\nanswer = ask_ai("Answer using only: " + line)',
        runTest(inp) {
          return { ok: true, output: `Found in notes.txt (Line 1) for '${inp}' -> Accurate Grounded Answer!`, msg: "RAG concept clear! (+100 XP)" };
        },
        quiz: { q: "RAG mein AI jawab dene se pehle kya karta hai?", opts: ["Aapke documents mein sahi jankari dhoondhta hai", "Game khelta hai", "PC band karta hai"], ans: 0 }
      },
      {
        id: "16",
        phase: "Chapter 3 • Honesty",
        title: "16. 'Mujhe Nahi Pata' Rule (No Guessing)",
        video: "https://ai.nextsem.online",
        explain: "Agar aapke notes mein jawab nahi hai, to AI ko bolna chahiye 'Mujhe nahi pata' — tukka nahi maarna chahiye.",
        inputLabel: "Koi bahar ka sawaal likhein:",
        defaultInput: "Aaj mausam kaisa hai?",
        starterCode: 'if not found_in_notes:\n    return "Mujhe iske baare mein notes mein nahi mila."',
        runTest(inp) {
          return { ok: true, output: `Query: "${inp}" -> Mujhe iske baare mein notes mein nahi mila.`, msg: "Anti-Hallucination Rule Passed! (+100 XP)" };
        },
        quiz: { q: "Jab AI ko notes mein jawab na mile to kya bolna best hai?", opts: ["Mujhe nahi pata", "Kuch bhi jhoot bol de", "Crash ho jaaye"], ans: 0 }
      }
    ]
  },
  {
    id: "ch4",
    tab: "Ch 4: AI Agents",
    title: "04 • KAAM KARNE WALA AI (AGENTS)",
    subtitle: "AI ko sirf chat se nikal kar real tasks karne wala banana",
    lessons: [
      {
        id: "17",
        phase: "Chapter 4 • Agent Basics",
        title: "17. Chatbot vs AI Agent",
        video: "https://ai.nextsem.online",
        explain: "Chatbot sirf text likhta hai. AI Agent aapke liye tools chala sakta hai — jaise file check karna, email bhejna, ya database update karna.",
        inputLabel: "Agent Task (send_email ya check_marks):",
        defaultInput: "check_marks",
        starterCode: 'run_agent_tool("{INPUT}")',
        runTest(inp) {
          return { ok: true, output: `Agent ne '${inp}' tool chalakar kaam poora kiya!`, msg: "Agent concept clear! (+100 XP)" };
        },
        quiz: { q: "Chatbot aur AI Agent mein kya farak hai?", opts: ["Agent tools chalakar real kaam karta hai", "Koi farak nahi", "Agent sirf photo hai"], ans: 0 }
      },
      {
        id: "18",
        phase: "Chapter 4 • Step Limit",
        title: "18. Agent Ko Safe Rakhna (Max Steps)",
        video: "https://ai.nextsem.online",
        explain: "Agent ek loop mein kaam karta hai. Hum limit (`max_steps = 5`) lagate hain taaki wo infinite loop mein na atke.",
        inputLabel: "Max Steps (1-10):",
        defaultInput: "5",
        starterCode: 'max_steps = {INPUT}\nfor step in range(1, max_steps + 1):\n    print("Step", step)',
        runTest(inp) {
          return { ok: true, output: `Agent safely stopped within ${inp} steps.`, msg: "Safe Loop Passed! (+100 XP)" };
        },
        quiz: { q: "Agent ko infinite loop se bachane ke liye kya lagate hain?", opts: ["max_steps limit", "Bold font", "Color"], ans: 0 }
      },
      {
        id: "19",
        phase: "Chapter 4 • Human Check",
        title: "19. Bade Faisle Par Insaan Ki Permission",
        video: "https://ai.nextsem.online",
        explain: "Agar AI ko Rs 500 bhejna ho to auto kar sakta hai, par Rs 5,00,000 par pehle insaan se Yes/No poochhna chahiye (Human-in-the-Loop).",
        inputLabel: "Amount (INR):",
        defaultInput: "50000",
        starterCode: 'if amount > 10000:\n    print("Wait: Teacher/Manager approval chahiye!")',
        runTest(inp) {
          const amt = Number(inp) || 0;
          return { ok: true, output: amt > 10000 ? `Rs ${amt} -> Paused for Human Approval!` : `Rs ${amt} -> Auto-approved safely.`, msg: "Safety Check Passed! (+100 XP)" };
        },
        quiz: { q: "Bade money transfer par AI ko kya karna chahiye?", opts: ["Insaan se approval lena", "Bina poochhe bhej dena", "Delete karna"], ans: 0 }
      },
      {
        id: "20",
        phase: "Chapter 4 • MCP Simple",
        title: "20. MCP: Sab Tools Ko Ek Cable Se Jodna",
        video: "https://ai.nextsem.online",
        explain: "Jaise ek USB-C cable har phone/laptop mein lagti hai, waise hi MCP ek standard tarika hai jisse AI Google Drive, GitHub aur DB se judta hai.",
        inputLabel: "Tool Name (drive ya github):",
        defaultInput: "github",
        starterCode: 'connect_mcp_tool("{INPUT}")',
        runTest(inp) {
          return { ok: true, output: `MCP Connected -> '${inp}' tool ready for AI!`, msg: "MCP clear ho gaya! (+100 XP)" };
        },
        quiz: { q: "MCP ka kaam kya hai?", opts: ["AI ko alag-alag tools (Drive/DB/GitHub) se jodna", "Screen brightness", "Music play"], ans: 0 }
      }
    ]
  },
  {
    id: "ch5",
    tab: "Ch 5: Launch & Jobs",
    title: "05 • TESTING, SAFETY & LIVE PROJECT",
    subtitle: "Apne AI ko test karna, privacy bachana aur live launch karna",
    lessons: [
      {
        id: "21",
        phase: "Chapter 5 • Testing",
        title: "21. AI Ko Test Karna (Evals)",
        video: "https://ai.nextsem.online",
        explain: "Sirf 'lag raha hai sahi chal raha hai' kaafi nahi. 20-50 sawaalon ki list banakar automatic test chalayein aur % score dekhein!",
        inputLabel: "Test Questions Count:",
        defaultInput: "20",
        starterCode: 'score = run_test_questions({INPUT})\nprint("Accuracy:", score, "%")',
        runTest(inp) {
          return { ok: true, output: `Tested ${inp} questions -> Accuracy: 95%!`, msg: "Testing Quest Passed! (+100 XP)" };
        },
        quiz: { q: "AI ki accuracy check karne ke liye kya karte hain?", opts: ["Automated Evals (Question Set)", "Tukke se guess", "Font change"], ans: 0 }
      },
      {
        id: "22",
        phase: "Chapter 5 • Cost Control",
        title: "22. Chhote Kaam Saste/Free AI Se Karna",
        video: "https://ai.nextsem.online",
        explain: "Har chhote kaam ke liye mehenga model use mat karein — simple kaam apne laptop par Ollama (free) ya saste model se karayein.",
        inputLabel: "Task Type (simple ya complex):",
        defaultInput: "simple",
        starterCode: 'model = "local-ollama" if "{INPUT}" == "simple" else "cloud-api"',
        runTest(inp) {
          return { ok: true, output: `Task '${inp}' -> ${inp === "simple" ? "Local Ollama (Rs 0 cost!)" : "Cloud API"}`, msg: "Cost Saving Passed! (+100 XP)" };
        },
        quiz: { q: "Laptop par free offline AI models chalane ke liye kya use hota hai?", opts: ["Ollama", "Notepad", "Calculator"], ans: 0 }
      },
      {
        id: "23",
        phase: "Chapter 5 • Privacy",
        title: "23. Privacy Guardrail (Aadhaar/Phone Block)",
        video: "https://ai.nextsem.online",
        explain: "Agar koi user apna 12-digit Aadhaar ya sensitive number daal de, to AI ko use block kar dena chahiye taaki data leak na ho.",
        inputLabel: "Test Text (try 1234 5678 9012):",
        defaultInput: "My ID is 1234 5678 9012",
        starterCode: 'if has_12_digits("{INPUT}"):\n    print("BLOCKED: Private ID mat daalein!")',
        runTest(inp) {
          const blocked = /\b\d{4}\s?\d{4}\s?\d{4}\b/.test(inp || "");
          return { ok: true, output: blocked ? "BLOCKED: Private 12-digit ID protected!" : "Safe text allowed.", msg: "Privacy Guardrail Passed! (+100 XP)" };
        },
        quiz: { q: "Sensitive ID number leak hone se kaun rokta hai?", opts: ["Guardrail check", "Loop", "Print"], ans: 0 }
      },
      {
        id: "24",
        phase: "Chapter 5 • Final Launch",
        title: "24. Apna Live Project Launch Karna",
        video: "https://ai.nextsem.online",
        explain: "Ab aapke paas 3 real cheezein hain: (1) Notes Q&A App, (2) Tool/MCP Agent, (3) Live Deployed Website. GitHub par README + live link lagayein!",
        inputLabel: "Aapke Final Project Ka Naam:",
        defaultInput: "NextSem BCA AI Helper",
        starterCode: 'project = "{INPUT}"\nprint("Live & Ready on GitHub + Web:", project)',
        runTest(inp) {
          return { ok: true, output: `CONGRATS! '${inp}' Ready for Students & Portfolio!`, msg: "Poora Track Complete! (+100 XP)" };
        },
        quiz: { q: "Portfolio mein sabse zyada value kis cheez ki hoti hai?", opts: ["Live working project link + real tests", "Sirf certificate", "Copy-paste clone"], ans: 0 }
      }
    ]
  }
];
