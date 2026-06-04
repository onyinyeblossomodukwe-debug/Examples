package food.cristovacouture;

public <!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Cristova Couture — Ready to Wear</title>
<link href="https://fonts.googleapis.com/css2?family=Cormorant+Garamond:ital,wght@0,300;0,400;0,500;1,300;1,400&family=Jost:wght@200;300;400;500&display=swap" rel="stylesheet">
<style>
  *, *::before, *::after { margin: 0; padding: 0; box-sizing: border-box; }

  :root {
    --cream: #F5F0E8;
    --bone: #EDE7D9;
    --sand: #C9B99A;
    --earth: #8B6F52;
    --dark: #1A1612;
    --charcoal: #2E2926;
    --mid: #6B5C4E;
    --accent: #B8975A;
    --white: #FDFAF5;
  }

  html { scroll-behavior: smooth; }

  body {
    font-family: 'Jost', sans-serif;
    background: var(--white);
    color: var(--dark);
    overflow-x: hidden;
  }

  /* NAV */
  nav {
    position: fixed;
    top: 0; left: 0; right: 0;
    z-index: 100;
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 1.5rem 4rem;
    background: rgba(253,250,245,0.92);
    backdrop-filter: blur(12px);
    border-bottom: 1px solid rgba(139,111,82,0.12);
    transition: padding 0.3s;
  }

  .nav-logo {
    font-family: 'Cormorant Garamond', serif;
    font-size: 1.6rem;
    font-weight: 400;
    letter-spacing: 0.12em;
    color: var(--dark);
    text-transform: uppercase;
    text-decoration: none;
  }

  .nav-links {
    display: flex;
    gap: 2.5rem;
    list-style: none;
  }

  .nav-links a {
    font-size: 0.72rem;
    letter-spacing: 0.2em;
    text-transform: uppercase;
    color: var(--mid);
    text-decoration: none;
    transition: color 0.2s;
    font-weight: 400;
  }

  .nav-links a:hover { color: var(--dark); }

  .nav-icons {
    display: flex;
    gap: 1.5rem;
    align-items: center;
  }

  .nav-icons button {
    background: none;
    border: none;
    cursor: pointer;
    color: var(--mid);
    font-size: 1.1rem;
    transition: color 0.2s;
  }

  .nav-icons button:hover { color: var(--dark); }

  /* HERO */
  .hero {
    min-height: 100vh;
    display: grid;
    grid-template-columns: 1fr 1fr;
    padding-top: 80px;
  }

  .hero-left {
    background: var(--cream);
    display: flex;
    flex-direction: column;
    justify-content: center;
    padding: 6rem 5rem 6rem 8rem;
    position: relative;
    overflow: hidden;
  }

  .hero-left::before {
    content: 'CC';
    position: absolute;
    top: -40px;
    left: -20px;
    font-family: 'Cormorant Garamond', serif;
    font-size: 28rem;
    color: rgba(139,111,82,0.06);
    font-weight: 300;
    line-height: 1;
    pointer-events: none;
    user-select: none;
  }

  .hero-eyebrow {
    font-size: 0.65rem;
    letter-spacing: 0.3em;
    text-transform: uppercase;
    color: var(--accent);
    margin-bottom: 1.5rem;
    font-weight: 400;
  }

  .hero-title {
    font-family: 'Cormorant Garamond', serif;
    font-size: clamp(3.5rem, 6vw, 6rem);
    font-weight: 300;
    line-height: 1.05;
    color: var(--dark);
    margin-bottom: 2rem;
  }

  .hero-title em {
    font-style: italic;
    color: var(--earth);
  }

  .hero-desc {
    font-size: 0.9rem;
    line-height: 1.8;
    color: var(--mid);
    max-width: 360px;
    margin-bottom: 3rem;
    font-weight: 300;
    letter-spacing: 0.02em;
  }

  .hero-cta {
    display: flex;
    gap: 1rem;
    align-items: center;
  }

  .btn-primary {
    background: var(--dark);
    color: var(--cream);
    border: none;
    padding: 1rem 2.5rem;
    font-family: 'Jost', sans-serif;
    font-size: 0.7rem;
    letter-spacing: 0.2em;
    text-transform: uppercase;
    cursor: pointer;
    text-decoration: none;
    transition: background 0.25s, color 0.25s;
    display: inline-block;
  }

  .btn-primary:hover {
    background: var(--earth);
  }

  .btn-ghost {
    background: transparent;
    color: var(--dark);
    border: 1px solid var(--sand);
    padding: 1rem 2rem;
    font-family: 'Jost', sans-serif;
    font-size: 0.7rem;
    letter-spacing: 0.2em;
    text-transform: uppercase;
    cursor: pointer;
    text-decoration: none;
    transition: all 0.25s;
    display: inline-block;
  }

  .btn-ghost:hover {
    border-color: var(--dark);
    color: var(--earth);
  }

  .hero-right {
    position: relative;
    background: var(--bone);
    overflow: hidden;
  }

  .hero-image-placeholder {
    width: 100%;
    height: 100%;
    display: flex;
    align-items: center;
    justify-content: center;
    background: linear-gradient(160deg, #D4C4AD 0%, #B8A48A 40%, #9C8468 100%);
    position: relative;
  }

  .hero-image-placeholder svg {
    width: 45%;
    opacity: 0.35;
  }

  .hero-tag {
    position: absolute;
    bottom: 3rem;
    left: 3rem;
    background: var(--white);
    padding: 1.2rem 1.8rem;
    border-left: 2px solid var(--accent);
  }

  .hero-tag-label {
    font-size: 0.6rem;
    letter-spacing: 0.25em;
    text-transform: uppercase;
    color: var(--mid);
    margin-bottom: 0.3rem;
  }

  .hero-tag-value {
    font-family: 'Cormorant Garamond', serif;
    font-size: 1.2rem;
    font-weight: 400;
    color: var(--dark);
  }

  /* MARQUEE */
  .marquee-strip {
    background: var(--dark);
    color: var(--cream);
    padding: 1rem 0;
    overflow: hidden;
    white-space: nowrap;
  }

  .marquee-inner {
    display: inline-flex;
    gap: 3rem;
    animation: marquee 20s linear infinite;
  }

  .marquee-inner span {
    font-size: 0.65rem;
    letter-spacing: 0.3em;
    text-transform: uppercase;
    color: var(--sand);
    font-weight: 300;
  }

  .marquee-inner .dot {
    color: var(--accent);
  }

  @keyframes marquee {
    from { transform: translateX(0); }
    to { transform: translateX(-50%); }
  }

  /* ABOUT */
  .about {
    padding: 8rem 8rem;
    display: grid;
    grid-template-columns: 1fr 1fr;
    gap: 6rem;
    align-items: center;
  }

  .about-visual {
    position: relative;
  }

  .about-card {
    background: var(--bone);
    aspect-ratio: 3/4;
    display: flex;
    align-items: center;
    justify-content: center;
    position: relative;
    overflow: hidden;
  }

  .about-card::after {
    content: '';
    position: absolute;
    inset: 0;
    background: linear-gradient(135deg, #C9B99A22 0%, #8B6F5222 100%);
  }

  .about-card-inner {
    width: 60%;
    opacity: 0.3;
  }

  .about-overlay-stat {
    position: absolute;
    top: -2rem;
    right: -2rem;
    background: var(--dark);
    color: var(--cream);
    padding: 2rem;
    width: 160px;
    text-align: center;
  }

  .stat-num {
    font-family: 'Cormorant Garamond', serif;
    font-size: 3rem;
    font-weight: 300;
    line-height: 1;
    color: var(--accent);
  }

  .stat-label {
    font-size: 0.6rem;
    letter-spacing: 0.2em;
    text-transform: uppercase;
    color: var(--sand);
    margin-top: 0.4rem;
  }

  .about-text .section-eyebrow {
    font-size: 0.65rem;
    letter-spacing: 0.3em;
    text-transform: uppercase;
    color: var(--accent);
    margin-bottom: 1.5rem;
  }

  .about-text h2 {
    font-family: 'Cormorant Garamond', serif;
    font-size: clamp(2.2rem, 3.5vw, 3.5rem);
    font-weight: 300;
    line-height: 1.2;
    color: var(--dark);
    margin-bottom: 2rem;
  }

  .about-text h2 em {
    font-style: italic;
    color: var(--earth);
  }

  .about-text p {
    font-size: 0.9rem;
    line-height: 1.9;
    color: var(--mid);
    margin-bottom: 1.5rem;
    font-weight: 300;
  }

  .about-pillars {
    display: flex;
    gap: 2rem;
    margin-top: 2.5rem;
  }

  .pillar {
    border-top: 1px solid var(--sand);
    padding-top: 1rem;
    flex: 1;
  }

  .pillar-title {
    font-family: 'Cormorant Garamond', serif;
    font-size: 1.1rem;
    font-weight: 400;
    color: var(--dark);
    margin-bottom: 0.4rem;
  }

  .pillar-text {
    font-size: 0.75rem;
    color: var(--mid);
    line-height: 1.7;
    font-weight: 300;
  }

  /* COLLECTIONS */
  .collections {
    padding: 6rem 8rem;
    background: var(--cream);
  }

  .section-header {
    display: flex;
    align-items: flex-end;
    justify-content: space-between;
    margin-bottom: 4rem;
  }

  .section-eyebrow {
    font-size: 0.65rem;
    letter-spacing: 0.3em;
    text-transform: uppercase;
    color: var(--accent);
    margin-bottom: 0.8rem;
  }

  .section-title {
    font-family: 'Cormorant Garamond', serif;
    font-size: clamp(2rem, 3vw, 3rem);
    font-weight: 300;
    color: var(--dark);
    line-height: 1.2;
  }

  .products-grid {
    display: grid;
    grid-template-columns: repeat(4, 1fr);
    gap: 1.5rem;
  }

  .product-card {
    cursor: pointer;
  }

  .product-image {
    aspect-ratio: 3/4;
    background: var(--bone);
    position: relative;
    overflow: hidden;
    margin-bottom: 1.2rem;
    display: flex;
    align-items: center;
    justify-content: center;
  }

  .product-image svg {
    width: 50%;
    opacity: 0.25;
    transition: transform 0.4s ease, opacity 0.4s;
  }

  .product-card:hover .product-image svg {
    transform: scale(1.05);
    opacity: 0.35;
  }

  .product-image .product-badge {
    position: absolute;
    top: 1rem;
    left: 1rem;
    background: var(--dark);
    color: var(--cream);
    font-size: 0.55rem;
    letter-spacing: 0.2em;
    text-transform: uppercase;
    padding: 0.35rem 0.7rem;
  }

  .product-image .product-overlay {
    position: absolute;
    bottom: 0;
    left: 0;
    right: 0;
    background: var(--dark);
    color: var(--cream);
    font-size: 0.65rem;
    letter-spacing: 0.2em;
    text-transform: uppercase;
    text-align: center;
    padding: 0.9rem;
    transform: translateY(100%);
    transition: transform 0.3s ease;
  }

  .product-card:hover .product-overlay {
    transform: translateY(0);
  }

  .product-name {
    font-family: 'Cormorant Garamond', serif;
    font-size: 1.15rem;
    font-weight: 400;
    color: var(--dark);
    margin-bottom: 0.3rem;
  }

  .product-sub {
    font-size: 0.72rem;
    color: var(--mid);
    letter-spacing: 0.05em;
    margin-bottom: 0.5rem;
    font-weight: 300;
  }

  .product-price {
    font-size: 0.8rem;
    color: var(--earth);
    letter-spacing: 0.05em;
  }

  /* LOOKBOOK */
  .lookbook {
    padding: 6rem 8rem;
    display: grid;
    grid-template-columns: 1.2fr 1fr;
    gap: 1.5rem;
    align-items: start;
  }

  .lookbook-main {
    background: var(--bone);
    aspect-ratio: 4/5;
    position: relative;
    display: flex;
    align-items: center;
    justify-content: center;
    overflow: hidden;
  }

  .lookbook-main svg { width: 40%; opacity: 0.2; }

  .lookbook-side {
    display: grid;
    grid-template-rows: 1fr 1fr;
    gap: 1.5rem;
  }

  .lookbook-small {
    background: var(--cream);
    aspect-ratio: 1/1;
    display: flex;
    align-items: center;
    justify-content: center;
    overflow: hidden;
  }

  .lookbook-small:last-child {
    background: var(--charcoal);
  }

  .lookbook-small svg { width: 40%; opacity: 0.2; }

  .lookbook-label {
    position: absolute;
    bottom: 2.5rem;
    left: 2.5rem;
    background: var(--white);
    padding: 1rem 1.5rem;
  }

  .lookbook-label-season {
    font-size: 0.6rem;
    letter-spacing: 0.25em;
    text-transform: uppercase;
    color: var(--mid);
    margin-bottom: 0.2rem;
  }

  .lookbook-label-name {
    font-family: 'Cormorant Garamond', serif;
    font-size: 1.3rem;
    font-weight: 400;
    color: var(--dark);
  }

  /* PHILOSOPHY */
  .philosophy {
    background: var(--dark);
    color: var(--cream);
    padding: 8rem;
    text-align: center;
    position: relative;
    overflow: hidden;
  }

  .philosophy::before {
    content: '"';
    position: absolute;
    top: -3rem;
    left: 50%;
    transform: translateX(-50%);
    font-family: 'Cormorant Garamond', serif;
    font-size: 30rem;
    color: rgba(255,255,255,0.03);
    line-height: 1;
    pointer-events: none;
  }

  .philosophy-quote {
    font-family: 'Cormorant Garamond', serif;
    font-size: clamp(2rem, 4vw, 4rem);
    font-weight: 300;
    font-style: italic;
    line-height: 1.3;
    color: var(--cream);
    max-width: 900px;
    margin: 0 auto 2rem;
    position: relative;
  }

  .philosophy-author {
    font-size: 0.7rem;
    letter-spacing: 0.3em;
    text-transform: uppercase;
    color: var(--sand);
  }

  /* NEWSLETTER */
  .newsletter {
    padding: 6rem 8rem;
    background: var(--bone);
    display: grid;
    grid-template-columns: 1fr 1fr;
    gap: 6rem;
    align-items: center;
  }

  .newsletter h2 {
    font-family: 'Cormorant Garamond', serif;
    font-size: clamp(2rem, 3vw, 3rem);
    font-weight: 300;
    color: var(--dark);
    line-height: 1.25;
    margin-bottom: 1rem;
  }

  .newsletter p {
    font-size: 0.88rem;
    color: var(--mid);
    line-height: 1.8;
    font-weight: 300;
  }

  .newsletter-form {
    display: flex;
    flex-direction: column;
    gap: 1rem;
  }

  .newsletter-form input[type="text"],
  .newsletter-form input[type="email"] {
    background: transparent;
    border: none;
    border-bottom: 1px solid var(--sand);
    padding: 0.8rem 0;
    font-family: 'Jost', sans-serif;
    font-size: 0.85rem;
    color: var(--dark);
    outline: none;
    transition: border-color 0.2s;
    font-weight: 300;
  }

  .newsletter-form input::placeholder { color: var(--mid); }

  .newsletter-form input:focus {
    border-bottom-color: var(--earth);
  }

  .newsletter-form .btn-primary {
    align-self: flex-start;
    margin-top: 0.5rem;
  }

  /* FOOTER */
  footer {
    background: var(--charcoal);
    color: var(--sand);
    padding: 5rem 8rem 3rem;
  }

  .footer-top {
    display: grid;
    grid-template-columns: 2fr 1fr 1fr 1fr;
    gap: 4rem;
    margin-bottom: 4rem;
    padding-bottom: 4rem;
    border-bottom: 1px solid rgba(201,185,154,0.15);
  }

  .footer-brand .logo {
    font-family: 'Cormorant Garamond', serif;
    font-size: 1.6rem;
    font-weight: 300;
    letter-spacing: 0.12em;
    color: var(--cream);
    text-transform: uppercase;
    margin-bottom: 1rem;
    display: block;
  }

  .footer-brand p {
    font-size: 0.82rem;
    line-height: 1.8;
    color: var(--mid);
    max-width: 260px;
    font-weight: 300;
  }

  .footer-col h4 {
    font-size: 0.65rem;
    letter-spacing: 0.25em;
    text-transform: uppercase;
    color: var(--sand);
    margin-bottom: 1.5rem;
    font-weight: 400;
  }

  .footer-col ul { list-style: none; }

  .footer-col li {
    margin-bottom: 0.8rem;
  }

  .footer-col a {
    font-size: 0.82rem;
    color: var(--mid);
    text-decoration: none;
    transition: color 0.2s;
    font-weight: 300;
  }

  .footer-col a:hover { color: var(--cream); }

  .footer-bottom {
    display: flex;
    justify-content: space-between;
    align-items: center;
    font-size: 0.72rem;
    color: var(--mid);
  }

  .footer-social {
    display: flex;
    gap: 1.5rem;
  }

  .footer-social a {
    color: var(--mid);
    text-decoration: none;
    font-size: 0.72rem;
    letter-spacing: 0.1em;
    transition: color 0.2s;
    text-transform: uppercase;
  }

  .footer-social a:hover { color: var(--cream); }

  /* ANIMATIONS */
  @keyframes fadeUp {
    from { opacity: 0; transform: translateY(24px); }
    to   { opacity: 1; transform: translateY(0); }
  }

  .hero-eyebrow { animation: fadeUp 0.8s ease 0.1s both; }
  .hero-title   { animation: fadeUp 0.8s ease 0.25s both; }
  .hero-desc    { animation: fadeUp 0.8s ease 0.4s both; }
  .hero-cta     { animation: fadeUp 0.8s ease 0.55s both; }

  /* PRODUCT PALETTE BACKGROUNDS */
  .p1 { background: #D4C8B8; }
  .p2 { background: #C5BAA8; }
  .p3 { background: #BAB0A0; }
  .p4 { background: #D0C5B2; }

  /* RESPONSIVE */
  @media (max-width: 1100px) {
    nav { padding: 1.5rem 2.5rem; }
    .hero { grid-template-columns: 1fr; }
    .hero-left { padding: 4rem 3rem; }
    .hero-right { min-height: 60vw; }
    .about { grid-template-columns: 1fr; padding: 4rem 2.5rem; gap: 3rem; }
    .collections { padding: 4rem 2.5rem; }
    .products-grid { grid-template-columns: repeat(2, 1fr); }
    .lookbook { grid-template-columns: 1fr; padding: 4rem 2.5rem; }
    .philosophy { padding: 5rem 3rem; }
    .newsletter { grid-template-columns: 1fr; padding: 4rem 2.5rem; gap: 3rem; }
    footer { padding: 4rem 2.5rem 2rem; }
    .footer-top { grid-template-columns: 1fr 1fr; gap: 2.5rem; }
  }
</style>
</head>
<body>

<!-- NAV -->
<nav>
  <a href="#" class="nav-logo">Cristova Couture</a>
  <ul class="nav-links">
    <li><a href="#collections">Collections</a></li>
    <li><a href="#lookbook">Lookbook</a></li>
    <li><a href="#about">About</a></li>
    <li><a href="#contact">Contact</a></li>
  </ul>
  <div class="nav-icons">
    <button aria-label="Search">
      <svg width="18" height="18" fill="none" stroke="currentColor" stroke-width="1.5" viewBox="0 0 24 24"><circle cx="11" cy="11" r="7"/><path d="m16.5 16.5 4 4"/></svg>
    </button>
    <button aria-label="Bag">
      <svg width="18" height="18" fill="none" stroke="currentColor" stroke-width="1.5" viewBox="0 0 24 24"><path d="M6 2L3 6v14a2 2 0 002 2h14a2 2 0 002-2V6l-3-4zM3 6h18M16 10a4 4 0 01-8 0"/></svg>
    </button>
  </div>
</nav>

<!-- HERO -->
<section class="hero">
  <div class="hero-left">
    <p class="hero-eyebrow">Ready to Wear — SS 2026</p>
    <h1 class="hero-title">
      Dressed<br>for the<br><em>Everyday</em>
    </h1>
    <p class="hero-desc">
      Cristova Couture is a ready-to-wear brand built on the belief that refined dressing should need no occasion. Each piece is crafted with intention — luxurious fabrics, considered silhouettes, and a quiet confidence that moves with you.
    </p>
    <div class="hero-cta">
      <a href="#collections" class="btn-primary">Shop the Collection</a>
      <a href="#about" class="btn-ghost">Our Story</a>
    </div>
  </div>
  <div class="hero-right">
    <div class="hero-image-placeholder">
      <svg viewBox="0 0 200 320" fill="none" xmlns="http://www.w3.org/2000/svg">
        <ellipse cx="100" cy="55" rx="30" ry="34" fill="#8B6F52"/>
        <path d="M60 100 Q55 140 50 200 Q48 230 55 280 L145 280 Q152 230 150 200 Q145 140 140 100 Q130 85 100 82 Q70 85 60 100Z" fill="#8B6F52"/>
        <path d="M60 100 Q45 110 30 140 L50 150 Q62 125 72 112Z" fill="#7A6048"/>
        <path d="M140 100 Q155 110 170 140 L150 150 Q138 125 128 112Z" fill="#7A6048"/>
        <line x1="100" y1="82" x2="100" y2="280" stroke="#6B5242" stroke-width="1.5" opacity="0.4"/>
        <ellipse cx="100" cy="55" rx="22" ry="24" fill="#A08060" opacity="0.4"/>
      </svg>
    </div>
    <div class="hero-tag">
      <div class="hero-tag-label">New Arrivals</div>
      <div class="hero-tag-value">Summer 2026</div>
    </div>
  </div>
</section>

<!-- MARQUEE -->
<div class="marquee-strip">
  <div class="marquee-inner">
    <span>Refined Ready-to-Wear</span><span class="dot">◆</span>
    <span>Cristova Couture</span><span class="dot">◆</span>
    <span>Effortless Elegance</span><span class="dot">◆</span>
    <span>Designed for Daily Life</span><span class="dot">◆</span>
    <span>Summer 2026</span><span class="dot">◆</span>
    <span>Crafted with Intention</span><span class="dot">◆</span>
    <span>Refined Ready-to-Wear</span><span class="dot">◆</span>
    <span>Cristova Couture</span><span class="dot">◆</span>
    <span>Effortless Elegance</span><span class="dot">◆</span>
    <span>Designed for Daily Life</span><span class="dot">◆</span>
    <span>Summer 2026</span><span class="dot">◆</span>
    <span>Crafted with Intention</span><span class="dot">◆</span>
  </div>
</div>

<!-- ABOUT -->
<section class="about" id="about">
  <div class="about-visual">
    <div class="about-card">
      <svg class="about-card-inner" viewBox="0 0 200 300" fill="none">
        <rect x="70" y="10" width="60" height="70" rx="30" fill="#8B6F52"/>
        <path d="M40 100 Q38 170 40 240 L160 240 Q162 170 160 100 Q145 80 100 78 Q55 80 40 100Z" fill="#8B6F52"/>
        <path d="M40 100 Q25 112 15 145 L45 155 Q52 125 62 108Z" fill="#7A6048"/>
        <path d="M160 100 Q175 112 185 145 L155 155 Q148 125 138 108Z" fill="#7A6048"/>
      </svg>
    </div>
    <div class="about-overlay-stat">
      <div class="stat-num">12+</div>
      <div class="stat-label">Years of Craft</div>
    </div>
  </div>
  <div class="about-text">
    <p class="section-eyebrow">Our Philosophy</p>
    <h2>Where <em>luxury</em> meets<br>everyday living</h2>
    <p>
      Founded on a simple conviction — that beautiful clothing should not be reserved for special occasions — Cristova Couture brings couture-level attention to detail to pieces worn every day.
    </p>
    <p>
      Every garment begins with fabric selection: natural fibres, responsible sourcing, and textiles that only improve with wear. From there, our design team builds shapes that are both considered and unpretentious — easy to live in, impossible to overlook.
    </p>
    <div class="about-pillars">
      <div class="pillar">
        <div class="pillar-title">Fabric First</div>
        <div class="pillar-text">Only natural, responsible fibres — silk, linen, and fine wools.</div>
      </div>
      <div class="pillar">
        <div class="pillar-title">Timeless Cut</div>
        <div class="pillar-text">Silhouettes that transcend season and hold their form for years.</div>
      </div>
      <div class="pillar">
        <div class="pillar-title">Quiet Luxury</div>
        <div class="pillar-text">Refinement expressed through restraint, not volume.</div>
      </div>
    </div>
  </div>
</section>

<!-- COLLECTIONS -->
<section class="collections" id="collections">
  <div class="section-header">
    <div>
      <p class="section-eyebrow">SS 2026</p>
      <h2 class="section-title">New Collection</h2>
    </div>
    <a href="#" class="btn-ghost">View All Pieces</a>
  </div>
  <div class="products-grid">

    <div class="product-card">
      <div class="product-image p1">
        <svg viewBox="0 0 160 240" fill="none"><ellipse cx="80" cy="38" rx="25" ry="28" fill="#8B6F52"/><path d="M45 75 Q42 130 42 200 L118 200 Q118 130 115 75 Q105 60 80 58 Q55 60 45 75Z" fill="#8B6F52"/><path d="M45 75 Q32 85 24 110 L46 118 Q52 95 60 82Z" fill="#7A6048"/><path d="M115 75 Q128 85 136 110 L114 118 Q108 95 100 82Z" fill="#7A6048"/></svg>
        <div class="product-overlay">Add to Bag</div>
      </div>
      <div class="product-name">Soleil Wrap Dress</div>
      <div class="product-sub">Natural Silk · Ivory</div>
      <div class="product-price">₦ 184,000</div>
    </div>

    <div class="product-card">
      <div class="product-image p2">
        <div class="product-badge">New</div>
        <svg viewBox="0 0 160 240" fill="none"><ellipse cx="80" cy="35" rx="22" ry="26" fill="#8B6F52"/><rect x="52" y="60" width="56" height="140" rx="4" fill="#8B6F52"/><rect x="36" y="60" width="20" height="80" rx="3" fill="#7A6048"/><rect x="104" y="60" width="20" height="80" rx="3" fill="#7A6048"/></svg>
        <div class="product-overlay">Add to Bag</div>
      </div>
      <div class="product-name">Colette Linen Suit</div>
      <div class="product-sub">Pure Linen · Sand</div>
      <div class="product-price">₦ 247,000</div>
    </div>

    <div class="product-card">
      <div class="product-image p3">
        <svg viewBox="0 0 160 240" fill="none"><ellipse cx="80" cy="36" rx="24" ry="27" fill="#8B6F52"/><path d="M50 68 Q45 100 44 180 L116 180 Q115 100 110 68 Q100 54 80 52 Q60 54 50 68Z" fill="#8B6F52"/><line x1="80" y1="52" x2="68" y2="180" stroke="#6B5242" stroke-width="1.5" opacity="0.5"/><line x1="80" y1="52" x2="92" y2="180" stroke="#6B5242" stroke-width="1.5" opacity="0.5"/></svg>
        <div class="product-overlay">Add to Bag</div>
      </div>
      <div class="product-name">Maison Midi Skirt</div>
      <div class="product-sub">Crepe Weave · Taupe</div>
      <div class="product-price">₦ 98,000</div>
    </div>

    <div class="product-card">
      <div class="product-image p4">
        <div class="product-badge">Limited</div>
        <svg viewBox="0 0 160 240" fill="none"><ellipse cx="80" cy="35" rx="23" ry="26" fill="#8B6F52"/><path d="M48 65 Q44 120 44 195 L116 195 Q116 120 112 65 Q100 50 80 48 Q60 50 48 65Z" fill="#8B6F52"/><path d="M48 65 L30 85 L42 92 L56 74Z" fill="#7A6048"/><path d="M112 65 L130 85 L118 92 L104 74Z" fill="#7A6048"/><line x1="80" y1="48" x2="80" y2="195" stroke="#6B5242" stroke-width="1" opacity="0.4" stroke-dasharray="4 4"/></svg>
        <div class="product-overlay">Add to Bag</div>
      </div>
      <div class="product-name">Riviera Trench</div>
      <div class="product-sub">Wool Blend · Stone</div>
      <div class="product-price">₦ 312,000</div>
    </div>

  </div>
</section>

<!-- LOOKBOOK -->
<section class="lookbook" id="lookbook">
  <div class="lookbook-main" style="position:relative;">
    <svg viewBox="0 0 200 320" fill="none"><ellipse cx="100" cy="52" rx="28" ry="32" fill="#8B6F52"/><path d="M58 95 Q54 155 52 260 L148 260 Q146 155 142 95 Q130 78 100 76 Q70 78 58 95Z" fill="#8B6F52"/><path d="M58 95 Q42 108 32 140 L54 150 Q62 120 74 105Z" fill="#7A6048"/><path d="M142 95 Q158 108 168 140 L146 150 Q138 120 126 105Z" fill="#7A6048"/></svg>
    <div class="lookbook-label">
      <div class="lookbook-label-season">Spring / Summer 2026</div>
      <div class="lookbook-label-name">The Soleil Edit</div>
    </div>
  </div>
  <div class="lookbook-side">
    <div class="lookbook-small">
      <svg viewBox="0 0 180 180" fill="none"><ellipse cx="90" cy="42" rx="22" ry="25" fill="#8B6F52"/><rect x="58" y="66" width="64" height="105" rx="4" fill="#8B6F52"/></svg>
    </div>
    <div class="lookbook-small">
      <svg viewBox="0 0 180 180" fill="none"><ellipse cx="90" cy="40" rx="20" ry="22" fill="#C9B99A"/><path d="M60 62 Q55 110 54 165 L126 165 Q125 110 120 62 Q110 50 90 48 Q70 50 60 62Z" fill="#C9B99A"/></svg>
    </div>
  </div>
</section>

<!-- PHILOSOPHY -->
<section class="philosophy">
  <p class="philosophy-quote">
    "Clothes are not a mask we wear — they are a quiet declaration of who we choose to be, in every unremarkable, beautiful moment."
  </p>
  <p class="philosophy-author">— Cristova Couture, Brand Manifesto</p>
</section>

<!-- NEWSLETTER -->
<section class="newsletter" id="contact">
  <div>
    <h2>Stay close to the collection</h2>
    <p>Be the first to know about new arrivals, exclusive edits, and invitations to our private trunk shows across Lagos, Abuja, and London.</p>
  </div>
  <div class="newsletter-form">
    <input type="text" placeholder="Your name">
    <input type="email" placeholder="Email address">
    <a href="#" class="btn-primary">Subscribe</a>
  </div>
</section>

<!-- FOOTER -->
<footer>
  <div class="footer-top">
    <div class="footer-brand">
      <span class="logo">Cristova Couture</span>
      <p>A ready-to-wear brand dedicated to quiet luxury and considered dressing. Designed for women who move through the world with intention.</p>
    </div>
    <div class="footer-col">
      <h4>Shop</h4>
      <ul>
        <li><a href="#">New Arrivals</a></li>
        <li><a href="#">Dresses</a></li>
        <li><a href="#">Tops &amp; Blouses</a></li>
        <li><a href="#">Trousers</a></li>
        <li><a href="#">Outerwear</a></li>
        <li><a href="#">Accessories</a></li>
      </ul>
    </div>
    <div class="footer-col">
      <h4>Company</h4>
      <ul>
        <li><a href="#">Our Story</a></li>
        <li><a href="#">Sustainability</a></li>
        <li><a href="#">Stockists</a></li>
        <li><a href="#">Press</a></li>
        <li><a href="#">Careers</a></li>
      </ul>
    </div>
    <div class="footer-col">
      <h4>Customer Care</h4>
      <ul>
        <li><a href="#">Sizing Guide</a></li>
        <li><a href="#">Shipping &amp; Returns</a></li>
        <li><a href="#">Care Instructions</a></li>
        <li><a href="#">Contact Us</a></li>
        <li><a href="#">FAQs</a></li>
      </ul>
    </div>
  </div>
  <div class="footer-bottom">
    <span>© 2026 Cristova Couture. All rights reserved.</span>
    <div class="footer-social">
      <a href="#">Instagram</a>
      <a href="#">Pinterest</a>
      <a href="#">WhatsApp</a>
    </div>
  </div>
</footer>

<script>
  // Smooth nav shrink on scroll
  const nav = document.querySelector('nav');
  window.addEventListener('scroll', () => {
    if (window.scrollY > 60) {
      nav.style.padding = '1rem 4rem';
    } else {
      nav.style.padding = '1.5rem 4rem';
    }
  });

  // Subtle reveal on scroll
  const reveals = document.querySelectorAll('.product-card, .pillar, .about-text h2, .lookbook-small');
  const observer = new IntersectionObserver((entries) => {
    entries.forEach(e => {
      if (e.isIntersecting) {
        e.target.style.opacity = '1';
        e.target.style.transform = 'translateY(0)';
      }
    });
  }, { threshold: 0.1 });

  reveals.forEach(el => {
    el.style.opacity = '0';
    el.style.transform = 'translateY(20px)';
    el.style.transition = 'opacity 0.6s ease, transform 0.6s ease';
    observer.observe(el);
  });
</script>
</body>
</html> {
    
}
