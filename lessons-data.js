window.AI_CHAPTERS = [
  {
    id: "ch1",
    tab: "Ch 1: Zero Python",
    title: "01 • ZERO-TO-PYTHON ADVENTURE",
    subtitle: "Zero coding knowledge se start — BCA students & beginners ke liye",
    lessons: [
      {
        id: "01",
        phase: "Chapter 1 • Zero Level (Variables)",
        title: "01. Print & Variables: Data Store Karna",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=390s",
        explain: "Variable ek dabba hai jisme hum apna naam ya number store karte hain. Teacher Tip: Students ko batayein ki '=' ka matlab value store karna hota hai. Neeche apna naam daalkar Run karein!",
        inputLabel: "Aapka Naam (Your Name):",
        defaultInput: "Manoj",
        starterCode: 'name = "{INPUT}"\ngoal = "AI Engineer 2027"\nprint("Hello " + name + "! Goal: " + goal)',
        runTest(inp, code) {
          const clean = (inp || "").trim() || "Student";
          const rendered = code.replace(/\{INPUT\}/g, clean);
          const ok = rendered.includes("print(") && rendered.toLowerCase().includes(clean.toLowerCase());
          return {
            ok,
            output: ok ? `Hello ${clean}! Goal: AI Engineer 2027` : "Hint: print(...) aur apna naam rakhein.",
            msg: ok ? `Shabaash ${clean}! Quest 01 Passed (+100 XP).` : "Code mein print(...) check karein."
          };
        },
        quiz: { q: "Python mein text ya number store karne ke liye kya banate hain?", opts: ["Variable", "Wallpaper", "Folder"], ans: 0 }
      },
      {
        id: "02",
        phase: "Chapter 1 • Zero Level (Numbers & Math)",
        title: "02. Numbers & Percentage Calculator",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=390s",
        explain: "Python calculator ki tarah `+`, `-`, `*`, `/` kar sakta hai. Marks daalkar percentage calculate karein (out of 500).",
        inputLabel: "Total Marks (out of 500):",
        defaultInput: "425",
        starterCode: 'marks = {INPUT}\npercent = (marks / 500) * 100\nprint("Percentage:", percent, "%")',
        runTest(inp, code) {
          const m = Number(inp);
          if (Number.isNaN(m) || m < 0 || m > 500) return { ok: false, output: "0 se 500 ke beech number daalein.", msg: "Enter valid marks (0-500)." };
          const pct = ((m / 500) * 100).toFixed(1);
          const ok = code.includes("/ 500") && code.includes("print(");
          return { ok, output: `Percentage: ${pct} %`, msg: ok ? "Math Quest Passed! (+100 XP)" : "Hint: (marks / 500) * 100 rakhein." };
        },
        quiz: { q: "Python mein multiply karne ke liye kaunsa symbol use hota hai?", opts: ["x", "*", "#"], ans: 1 }
      },
      {
        id: "03",
        phase: "Chapter 1 • Zero Level (Strings)",
        title: "03. Strings: Text Clean & Uppercase Karna",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=390s",
        explain: "`.strip()` extra spaces hatata hai aur `.upper()` text ko CAPITAL banata hai — AI prompts aur caching mein ye roz kaam aata hai!",
        inputLabel: "Koi naam spaces ke saath likhein:",
        defaultInput: "  aashish bca  ",
        starterCode: 'raw = "{INPUT}"\nclean = raw.strip().upper()\nprint(clean)',
        runTest(inp, code) {
          const clean = (inp || "").trim().toUpperCase();
          const ok = clean.length > 0 && code.includes(".strip()") && code.includes(".upper()");
          return { ok, output: clean || "(empty)", msg: ok ? `Cleaned: "${clean}" (+100 XP)` : "Hint: .strip() aur .upper() use karein." };
        },
        quiz: { q: "Text ke aage-peeche ke extra spaces kaun hatata hai?", opts: [".strip()", ".bold()", ".close()"], ans: 0 }
      },
      {
        id: "04",
        phase: "Chapter 1 • Zero Level (If / Else)",
        title: "04. If / Else: Decision Logic",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=620s",
        explain: "Swiggy example: agar delivery 45 minute se zyada late hai to Rs 100 coupon do, warna normal delivery. Delay minutes daalkar test karein!",
        inputLabel: "Delivery Delay (Minutes):",
        defaultInput: "50",
        starterCode: 'delay = {INPUT}\nif delay > 45:\n    print("Coupon Approved: Rs 100")\nelse:\n    print("On Time / No Coupon")',
        runTest(inp, code) {
          const d = Number(inp);
          if (Number.isNaN(d)) return { ok: false, output: "Valid number daalein.", msg: "Enter a number." };
          const ok = code.includes("if ") && code.includes("else:");
          return { ok, output: `delay=${d} -> ${d > 45 ? "Coupon Approved: Rs 100" : "On Time / No Coupon"}`, msg: ok ? "Decision Quest Passed! (+100 XP)" : "if aur else: rakhein." };
        },
        quiz: { q: "Agar delay = 30 ho, to `if delay > 45:` mein kya chalega?", opts: ["if block", "else block", "dono"], ans: 1 }
      },
      {
        id: "05",
        phase: "Chapter 1 • Zero Level (Loops)",
        title: "05. For Loops: Ek Kaam Baar-Baar Karna",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=1070s",
        explain: "Loop ek hi kaam ko baar-baar chalata hai — jaise 5 policies check karna ya AI agent ka loop.",
        inputLabel: "Loop Count (1 to 10):",
        defaultInput: "4",
        starterCode: 'for i in range(1, {INPUT} + 1):\n    print("Checking policy #" + str(i))',
        runTest(inp, code) {
          const n = Math.min(Math.max(parseInt(inp, 10) || 0, 0), 10);
          const ok = n > 0 && code.includes("for ") && code.includes("in range");
          return {
            ok,
            output: n > 0 ? Array.from({ length: n }, (_, i) => `Checking policy #${i + 1}`).join("\n") : "1-10 number daalein.",
            msg: ok ? `Loop ${n}x complete! (+100 XP)` : "for i in range(...) use karein."
          };
        },
        quiz: { q: "AI Agent ka tool-calling loop kis se chalta hai?", opts: ["while / for loop", "Sirf HTML", "Mouse"], ans: 0 }
      },
      {
        id: "06",
        phase: "Chapter 1 • Zero Level (Lists & Dicts)",
        title: "06. Lists & Dictionaries: Order Lookup",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=760s",
        explain: "Dictionary mein key -> value pairs hote hain (jaise Order ID -> Refund Rule). SWG-1042 ya SWG-9999 test karein!",
        inputLabel: "Order ID (SWG-1042 ya SWG-9999):",
        defaultInput: "SWG-1042",
        starterCode: 'rules = {"SWG-1042": "Full Refund Approved", "SWG-9999": "Blocked: Fraud Flag"}\nprint(rules.get("{INPUT}", "Not Found"))',
        runTest(inp, code) {
          const rules = { "SWG-1042": "Full Refund Approved", "SWG-9999": "Blocked: Fraud Flag" };
          const key = (inp || "").trim().toUpperCase();
          const ok = code.includes("rules") && Boolean(rules[key]);
          return { ok, output: `${key} -> ${rules[key] || "Not Found"}`, msg: ok ? "Dictionary Quest Passed! (+100 XP)" : "SWG-1042 ya SWG-9999 try karein." };
        },
        quiz: { q: "Key-Value data store karne ke liye kya use hota hai?", opts: ["Dictionary { }", "Comment #", "Print"], ans: 0 }
      },
      {
        id: "07",
        phase: "Chapter 1 • Zero Level (Functions)",
        title: "07. Functions (`def`): Reusable Code",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=390s",
        explain: "`def` se hum ek kaam ko naam dekar baar-baar use kar sakte hain — har AI tool ek Python function hi hota hai!",
        inputLabel: "Student Name:",
        defaultInput: "Manisha",
        starterCode: 'def greet(student):\n    return "Welcome to AI Class, " + student\nprint(greet("{INPUT}"))',
        runTest(inp, code) {
          const s = (inp || "").trim() || "Student";
          const ok = code.includes("def ") && code.includes("return ");
          return { ok, output: ok ? `Welcome to AI Class, ${s}` : "def aur return check karein.", msg: ok ? "Function Quest Passed! (+100 XP)" : "def + return zaroori hai." };
        },
        quiz: { q: "Python mein function kis keyword se banta hai?", opts: ["def", "func", "sub"], ans: 0 }
      },
      {
        id: "08",
        phase: "Chapter 1 • Zero Level (Try / Except)",
        title: "08. Error Handling: Crash Se Bachna",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=480s",
        explain: "Production apps kabhi crash nahi honi chahiye. `try / except` galat input aane par app ko safely sambhalta hai.",
        inputLabel: "Number ya Text daalein (e.g. abc ya 25):",
        defaultInput: "abc",
        starterCode: 'try:\n    val = int("{INPUT}")\n    print("Valid number:", val)\nexcept ValueError:\n    print("Handled safely: Please enter digits!")',
        runTest(inp, code) {
          const ok = code.includes("try:") && code.includes("except");
          const isNum = /^-?\d+$/.test((inp || "").trim());
          return {
            ok,
            output: isNum ? `Valid number: ${inp.trim()}` : "Handled safely: Please enter digits!",
            msg: ok ? "Zero-to-Python Chapter 1 Complete! (+100 XP)" : "try: aur except rakhein."
          };
        },
        quiz: { q: "Galat input par program crash hone se kaun bachata hai?", opts: ["try / except", "Delete key", "Font size"], ans: 0 }
      }
    ]
  },
  {
    id: "ch2",
    tab: "Ch 2: Month 1 Prod",
    title: "02 • MONTH 1: PRODUCTION PYTHON",
    subtitle: "uv, async, Pydantic, FastAPI, PostgreSQL (pgvector), Git & Docker",
    lessons: [
      {
        id: "09",
        phase: "Chapter 2 • Month 1 (uv & Type Hints)",
        title: "09. Virtualenvs (uv) & Type Hints",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=390s",
        explain: "Har project ke liye `uv venv` se alag environment banate hain aur Type Hints (`name: str`) se bugs pehle hi pakde jaate hain.",
        inputLabel: "Project Name:",
        defaultInput: "rag-api",
        starterCode: 'uv venv .venv\nuv pip install fastapi pydantic\n# Typed function:\ndef ask(query: str) -> str:\n    return query',
        runTest(inp, code) {
          const ok = code.includes("uv ") && code.includes(": str");
          return { ok, output: `Created isolated env for '${inp}' with FastAPI + Pydantic!`, msg: ok ? "uv + Type Hints Passed! (+100 XP)" : "uv aur : str check karein." };
        },
        quiz: { q: "Modern Python mein fast package/env tool kaunsa hai?", opts: ["uv", "notepad", "paint"], ans: 0 }
      },
      {
        id: "10",
        phase: "Chapter 2 • Month 1 (Async)",
        title: "10. Async Parallel LLM API Calls",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=390s",
        explain: "150 LLM calls ek-ek karke nahi, `asyncio.gather()` se parallel chalayi jaati hain — time 45s se ghatkar <1s ho jaata hai!",
        inputLabel: "Parallel Calls Count:",
        defaultInput: "150",
        starterCode: 'import asyncio\nresults = await asyncio.gather(*calls)',
        runTest(inp, code) {
          const c = parseInt(inp, 10) || 10;
          const ok = code.includes("asyncio.gather") && c > 0;
          return { ok, output: `Sequential: ${(c * 0.3).toFixed(1)}s -> Parallel: 0.32s for ${c} calls!`, msg: ok ? "Async Quest Passed! (+100 XP)" : "asyncio.gather rakhein." };
        },
        quiz: { q: "Parallel API calls chalane ke liye Python mein kya use hota hai?", opts: ["asyncio.gather()", "time.sleep()", "print()"], ans: 0 }
      },
      {
        id: "11",
        phase: "Chapter 2 • Month 1 (Pydantic)",
        title: "11. Pydantic Structured JSON Output",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=425s",
        explain: "LLMs random text de sakte hain — Pydantic se hum strict JSON fields (`order_id`, `eligible`) enforce karte hain.",
        inputLabel: "Order ID:",
        defaultInput: "SWG-9942",
        starterCode: 'class Refund(BaseModel):\n    order_id: str = "{INPUT}"\n    eligible: bool = True',
        runTest(inp, code) {
          const ok = code.includes("BaseModel") && code.includes("eligible");
          return { ok, output: `Validated JSON: {"order_id": "${inp}", "eligible": true}`, msg: ok ? "Pydantic Passed! (+100 XP)" : "BaseModel use karein." };
        },
        quiz: { q: "Structured JSON validate karne ka best Python tool?", opts: ["Pydantic", "CSS", "HTML"], ans: 0 }
      },
      {
        id: "12",
        phase: "Chapter 2 • Month 1 (FastAPI & Docker)",
        title: "12. FastAPI, pgvector & Docker",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=480s",
        explain: "FastAPI async backend deta hai, PostgreSQL (`pgvector`) embeddings store karta hai, aur Docker har server par app same chalata hai.",
        inputLabel: "API Route:",
        defaultInput: "/ask",
        starterCode: '@app.post("{INPUT}")\nasync def ask_ai(query: str):\n    return {"status": "Docker Ready"}',
        runTest(inp, code) {
          const ok = (inp || "").startsWith("/") && code.includes("@app.post") && code.includes("async def");
          return { ok, output: `POST http://0.0.0.0:8000${inp} -> 200 OK`, msg: ok ? "Month 1 Complete! (+100 XP)" : "Route '/' se start karein." };
        },
        quiz: { q: "Postgres mein vector embeddings store karne ke liye kya use hota hai?", opts: ["pgvector", "Excel", "VLC"], ans: 0 }
      }
    ]
  },
  {
    id: "ch3",
    tab: "Ch 3: Month 2 RAG",
    title: "03 • MONTH 2: LLM & PRODUCTION RAG",
    subtitle: "Token Economics, Prompt Caching, Hybrid Search (BM25) & Citations",
    lessons: [
      {
        id: "13",
        phase: "Chapter 3 • Month 2 (LLM Internals)",
        title: "13. Tokens, Context Window & Temperature",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=620s",
        explain: "LLMs words nahi, Tokens padhte hain. Temperature=0 factual RAG ke liye best hai, aur Context Window limit ka dhyan rakhna zaroori hai.",
        inputLabel: "Temperature (0.0 to 1.0):",
        defaultInput: "0.0",
        starterCode: 'temp = {INPUT}\n# 0.0 = Factual/Deterministic, 0.9 = Creative',
        runTest(inp) {
          const t = Number(inp);
          const ok = !Number.isNaN(t) && t >= 0 && t <= 1;
          return { ok, output: `temp=${t} -> ${t <= 0.2 ? "Best for Factual RAG & Policy Lookup!" : "Creative Mode (Higher hallucination risk)"}`, msg: ok ? "LLM Internals Passed! (+100 XP)" : "0.0 se 1.0 ke beech daalein." };
        },
        quiz: { q: "Factual RAG answers ke liye Temperature kya rakhna chahiye?", opts: ["0.0 - 0.1", "2.0", "100"], ans: 0 }
      },
      {
        id: "14",
        phase: "Chapter 3 • Month 2 (Caching)",
        title: "14. Context Engineering & Prompt Caching",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=690s",
        explain: "Same query baar-baar LLM ko bhejne se paise jalte hain. Caching se 0 ms aur 0 token lagte hain! Same query 2 baar Run karein.",
        inputLabel: "Ask a Question:",
        defaultInput: "What is RAG?",
        starterCode: 'key = query.lower().strip()\nif key in cache:\n    return cache[key]',
        runTest(inp) {
          const q = (inp || "").trim().toLowerCase();
          if (!q) return { ok: false, output: "Query likhein.", msg: "Enter a query." };
          window._demoCache = window._demoCache || {};
          const hit = Boolean(window._demoCache[q]);
          window._demoCache[q] = true;
          return { ok: true, output: hit ? "CACHE HIT! 0.0 ms | 0 Tokens!" : "FIRST CALL (250 ms) -> Cached! Dubara Run dabayein.", msg: hit ? "Prompt Caching Passed! (+100 XP)" : "Cached! Ab dubara Run karein." };
        },
        quiz: { q: "Prompt Caching ka sabse bada fayda?", opts: ["Cost & latency 50%+ kam hoti hai", "Font bada hota hai", "Video banti hai"], ans: 0 }
      },
      {
        id: "15",
        phase: "Chapter 3 • Month 2 (Hybrid RAG)",
        title: "15. Hybrid Search: BM25 + Vector + Re-rank",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=760s",
        explain: "Naive RAG exact Order IDs par fail hota hai. BM25 keyword search + Vector + Cross-Encoder Re-ranking se accuracy jump hoti hai!",
        inputLabel: "Order Query (SWG-1042 ya SWG-9999):",
        defaultInput: "SWG-9999",
        starterCode: 'hybrid_score = 0.65 * bm25 + 0.35 * vector_sim + id_boost',
        runTest(inp) {
          const q = (inp || "").toLowerCase();
          if (q.includes("swg-1042")) return { ok: true, output: "BM25 Match: SWG-1042 -> Full refund approved.", msg: "Hybrid Search Passed! (+100 XP)" };
          if (q.includes("swg-9999")) return { ok: true, output: "BM25 Match: SWG-9999 -> Flagged for abuse, no auto refund.", msg: "Hybrid Search Passed! (+100 XP)" };
          return { ok: true, output: "Semantic Match -> Searching top 20 chunks + Re-ranking.", msg: "Hybrid Search Passed! (+100 XP)" };
        },
        quiz: { q: "Exact Order IDs pakadne ke liye Vector ke saath kya lagate hain?", opts: ["BM25 Keyword Search", "CSS Grid", "Random"], ans: 0 }
      },
      {
        id: "16",
        phase: "Chapter 3 • Month 2 (Citations)",
        title: "16. Exact Citations & 'I don't know' Guard",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=860s",
        explain: "Trust build karne ke liye exact document + line number citation dein, aur answer na mile to 'I don't know' bolein.",
        inputLabel: "Out-of-scope query (e.g. pizza price):",
        defaultInput: "What is pizza price?",
        starterCode: 'if best_score < 0.35:\n    return "I don\'t know"\nreturn f"{answer} [Citation: {doc_id} Line {line}]"',
        runTest(inp) {
          const q = (inp || "").toLowerCase();
          const known = q.includes("swg") || q.includes("refund");
          return { ok: true, output: known ? "Rule found [Citation: policies.md • Line 3]" : "I don't know — no matching rule found.", msg: "Grounding Quest Passed! (+100 XP)" };
        },
        quiz: { q: "Answer knowledge base mein na ho to LLM ko kya bolna chahiye?", opts: ["I don't know", "Kuch bhi guess kar de", "Error 404"], ans: 0 }
      }
    ]
  },
  {
    id: "ch4",
    tab: "Ch 4: Agents & MCP",
    title: "04 • MONTHS 3–4: AI AGENTS & MCP",
    subtitle: "Pure Python Agent Loop, LangGraph, Human-in-the-Loop & MCP Server",
    lessons: [
      {
        id: "17",
        phase: "Chapter 4 • Months 3–4 (Agents)",
        title: "17. Chatbot vs Autonomous AI Agent",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=1050s",
        explain: "Chatbot sirf jawab deta hai; AI Agent tools chalakar DB check karta hai, files edit karta hai aur emails bhejta hai.",
        inputLabel: "Task (check_refund ya send_email):",
        defaultInput: "send_email",
        starterCode: 'agent_tools = ["query_db", "edit_file", "send_email"]\nrun_tool("{INPUT}")',
        runTest(inp) {
          return { ok: true, output: `Agent executed tool '${inp}' autonomously!`, msg: "Agent Concept Passed! (+100 XP)" };
        },
        quiz: { q: "Chatbot aur AI Agent mein main farak?", opts: ["Agent tools chalakar action leta hai", "Dono same hain", "Agent sirf UI hai"], ans: 0 }
      },
      {
        id: "18",
        phase: "Chapter 4 • Months 3–4 (Loop)",
        title: "18. Pure Python while-True Agent Loop",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=1090s",
        explain: "Frameworks (LangGraph) se pehle pure Python mein `while step < max_steps` loop likhkar tool-calling aur retries samjhein.",
        inputLabel: "Max Steps (1-10):",
        defaultInput: "5",
        starterCode: 'while step < {INPUT}:\n    step += 1\n    if task_done: break',
        runTest(inp, code) {
          const ok = code.includes("while ") && code.includes("break");
          return { ok, output: `Agent loop completed safely within ${inp} max_steps!`, msg: ok ? "Agent Loop Passed! (+100 XP)" : "while aur break rakhein." };
        },
        quiz: { q: "Agent infinite loop mein na phase iske liye kya lagate hain?", opts: ["max_steps limit", "Bold font", "CSS"], ans: 0 }
      },
      {
        id: "19",
        phase: "Chapter 4 • Months 3–4 (HITL)",
        title: "19. LangGraph & Human-in-the-Loop",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=1180s",
        explain: "Bade financial actions (e.g., > Rs 10,000 refund) par agent ruk kar Human manager ki approval leta hai.",
        inputLabel: "Refund Amount (INR):",
        defaultInput: "500000",
        starterCode: 'if amount > 10000:\n    ask_human_approval()\nelse:\n    auto_approve()',
        runTest(inp) {
          const amt = Number(inp) || 0;
          return {
            ok: true,
            output: amt > 10000 ? `Rs ${amt} > 10,000 -> PAUSED for Human Manager Approval!` : `Rs ${amt} <= 10,000 -> Auto-Approved.`,
            msg: "Human-in-the-Loop Passed! (+100 XP)"
          };
        },
        quiz: { q: "Rs 5 lakh transfer jaise risky action par kya lagate hain?", opts: ["Human-in-the-Loop checkpoint", "No check", "Auto-delete"], ans: 0 }
      },
      {
        id: "20",
        phase: "Chapter 4 • Months 3–4 (MCP)",
        title: "20. Custom MCP Server (USB-C of AI)",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=1245s",
        explain: "Model Context Protocol (MCP) ek open standard hai jisse koi bhi AI agent aapke tools (Drive, DB, GitHub) se connect ho sakta hai.",
        inputLabel: "MCP Method (tools/list ya tools/call):",
        defaultInput: "tools/list",
        starterCode: '{"jsonrpc": "2.0", "id": 1, "method": "{INPUT}"}',
        runTest(inp) {
          const m = (inp || "").trim();
          const ok = m === "tools/list" || m === "tools/call";
          return { ok, output: ok ? `MCP Server 200 OK -> Handled '${m}'` : "Use tools/list or tools/call", msg: ok ? "MCP Quest Passed! (+100 XP)" : "tools/list try karein." };
        },
        quiz: { q: "MCP ko AI world ka kya kaha gaya hai?", opts: ["USB-C port of AI", "Browser tab", "Mouse"], ans: 0 }
      }
    ]
  },
  {
    id: "ch5",
    tab: "Ch 5: Evals & Safety",
    title: "05 • MONTH 5: EVALS, GUARDRAILS & LLMOPS",
    subtitle: "Automated Evals (DeepEval/Ragas), LangSmith, PII Guardrails & LoRA",
    lessons: [
      {
        id: "21",
        phase: "Chapter 5 • Month 5 (Evals)",
        title: "21. Automated Evals (Stop Vibe Checking)",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=1370s",
        explain: "Model ya prompt badalne par feelings se nahi, 50-60 tricky questions ke automated Eval Scoreboard (Relevance, Faithfulness) se check karein.",
        inputLabel: "Test Questions Count:",
        defaultInput: "50",
        starterCode: 'score = run_eval_suite(dataset_size={INPUT})\nprint("Faithfulness:", score)',
        runTest(inp) {
          return { ok: true, output: `Ran ${inp} tricky eval questions -> Scoreboard: 96.0% Accuracy!`, msg: "Evals Quest Passed! (+100 XP)" };
        },
        quiz: { q: "Interview mein 'I felt it worked fine' ko kya kehte hain?", opts: ["Vibe checking (Red flag!)", "Unit test", "MCP"], ans: 0 }
      },
      {
        id: "22",
        phase: "Chapter 5 • Month 5 (LLMOps)",
        title: "22. Observability & Cost Optimization",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=1460s",
        explain: "LangSmith se latency aur per-query cost track karein; chhote tasks ke liye Ollama/Decisions API use karke 50%+ cost bachayein.",
        inputLabel: "Model Choice (ollama ya frontier):",
        defaultInput: "ollama",
        starterCode: 'route = "local_ollama" if simple_task else "frontier_api"',
        runTest(inp) {
          const isLocal = (inp || "").toLowerCase().includes("ollama");
          return { ok: true, output: isLocal ? "Routed to local Ollama -> Rs 0 API cost!" : "Routed to Frontier API for complex reasoning.", msg: "Cost Optimization Passed! (+100 XP)" };
        },
        quiz: { q: "Laptop par free open-weight AI models chalane ka tool?", opts: ["Ollama", "Paint", "Notepad"], ans: 0 }
      },
      {
        id: "23",
        phase: "Chapter 5 • Month 5 (Guardrails)",
        title: "23. PII Guardrails & API Failover",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=1520s",
        explain: "Aadhaar/SSN jaisa sensitive data leak hone se rokein, aur primary LLM down hone par backup API par failover karein.",
        inputLabel: "Test Input (try 1234 5678 9012):",
        defaultInput: "My Aadhaar is 1234 5678 9012",
        starterCode: 'if regex_12_digits(user_input):\n    return "BLOCKED_PII"',
        runTest(inp) {
          const blocked = /\b\d{4}\s?\d{4}\s?\d{4}\b/.test(inp || "");
          return { ok: true, output: blocked ? "BLOCKED_PII: Sensitive 12-digit ID blocked!" : "Safe query allowed.", msg: "Guardrails Quest Passed! (+100 XP)" };
        },
        quiz: { q: "Primary OpenAI/Gemini API down ho to kya karna chahiye?", opts: ["Backup provider par auto-failover", "Blank screen dikhayein", "Restart PC"], ans: 0 }
      },
      {
        id: "24",
        phase: "Chapter 5 & 6 • Final Capstone",
        title: "24. LoRA Basics & Live Capstone Launch",
        video: "https://www.youtube.com/watch?v=qi95XCEGgrA&t=1650s",
        explain: "90% cases mein RAG + Context Engineering fine-tuning (LoRA) ko beat karta hai. Capstone project ko FastAPI + Docker par bina login gate ke deploy karein!",
        inputLabel: "Capstone Name:",
        defaultInput: "Automated Resume Screener",
        starterCode: 'projects = ["Hybrid RAG + Evals", "Custom MCP Server", "{INPUT}"]\nprint("Portfolio Ready!")',
        runTest(inp) {
          return { ok: true, output: `Portfolio Ready: Hybrid RAG + MCP Server + ${inp} (Live Docker URL, No Login Gate)!`, msg: "CONGRATULATIONS! Full 2027 Track Complete! (+100 XP)" };
        },
        quiz: { q: "Resume par kaunsa project DELETE karna chahiye?", opts: ["Generic 'Chat with PDF' wrapper", "Hybrid RAG with Eval Scoreboard", "Custom MCP Server"], ans: 0 }
      }
    ]
  }
];
