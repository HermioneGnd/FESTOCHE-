import React, { useState, useEffect } from 'react';
import MerchShop from './components/MerchShop';
import { Artist, PurchaseDetails, CartItem, TicketClass, UserRole } from './types';
import Lineup from './components/Lineup';
import TicketPortal from './components/TicketPortal';
import TicketList from './components/TicketList';
import ArtistDetailModal from './components/ArtistDetailModal';
import ArtistSetlist from './components/ArtistSetlist';
import { ARTISTS as initialArtistsData } from './data/festivalData';
const heroImage = '/src/assets/images/festival_hero_1780478284403.png';
import { Compass, Calendar, Sparkles, MapPin, Music, HelpCircle, ArrowRight, CheckCircle2, Ticket, Award, MessageSquareCode, Clock } from 'lucide-react';
import { motion, AnimatePresence } from 'motion/react';

export default function App() {
  const [role, setRole] = useState<UserRole>('client');
  const [activeTab, setActiveTab] = useState<'lineup' | 'tickets' | 'merch' | 'my-passes' | 'setlist'>('lineup');

  const [artists, setArtists] = useState<Artist[]>(initialArtistsData);
  const [selectedArtist, setSelectedArtist] = useState<Artist | null>(null);
  const [purchases, setPurchases] = useState<PurchaseDetails[]>([]);
  const [successPurchase, setSuccessPurchase] = useState<PurchaseDetails | null>(null);
  const [cartMerchItems, setCartMerchItems] = useState<CartItem[]>([]);
  const [initialTicketType, setInitialTicketType] = useState<TicketClass | undefined>(undefined);
  const [initialTicketDay, setInitialTicketDay] = useState<string | undefined>(undefined);

  // Live countdown states
  const [timeLeft, setTimeLeft] = useState({ days: 0, hours: 0, minutes: 0, seconds: 0, finished: false });

  // Sync purchases from localStorage
  useEffect(() => {
    const activePasses = localStorage.getItem('aetheris_passes');
    if (activePasses) {
      try {
        setPurchases(JSON.parse(activePasses));
      } catch (e) {
        setPurchases([]);
      }
    }
  }, []);

  const handleReloadPasses = () => {
    const activePasses = localStorage.getItem('aetheris_passes');
    if (activePasses) {
      try {
        setPurchases(JSON.parse(activePasses));
      } catch (e) {
        setPurchases([]);
      }
    } else {
      setPurchases([]);
    }
  };

  const handlePurchaseSuccess = (details: PurchaseDetails) => {
    setSuccessPurchase(details);
    setCartMerchItems([]);
    handleReloadPasses();
  };

  const handleBuyTicketsForDay = (day?: string) => {
    if (day) {
      setInitialTicketType('GA-1DAY');
      setInitialTicketDay(day);
    } else {
      setInitialTicketType('GA-3DAY');
      setInitialTicketDay(undefined);
    }
    setActiveTab('tickets');
    setSelectedArtist(null);
  };

  // Festival Countdown Clock Calculation
  useEffect(() => {
    const festivalDate = new Date('2026-06-19T14:00:00').getTime();

    const timer = setInterval(() => {
      const now = new Date().getTime();
      const diff = festivalDate - now;

      if (diff <= 0) {
        setTimeLeft({ days: 0, hours: 0, minutes: 0, seconds: 0, finished: true });
        clearInterval(timer);
      } else {
        const d = Math.floor(diff / (1000 * 60 * 60 * 24));
        const h = Math.floor((diff % (1000 * 60 * 60 * 24)) / (1000 * 60 * 60));
        const m = Math.floor((diff % (1000 * 60 * 60)) / (1000 * 60));
        const s = Math.floor((diff % (1000 * 60)) / 1000);
        setTimeLeft({ days: d, hours: h, minutes: m, seconds: s, finished: false });
      }
    }, 1000);

    return () => clearInterval(timer);
  }, []);

  return (
    <div id="application-container" className="min-h-screen flex flex-col bg-[var(--color-base-pink)] text-black font-mono selection:bg-[var(--color-base-red)] selection:text-white">

      <div className="sticky top-0 z-50 flex flex-col w-full">
        {/* FIXED ROLE SWITCHER TOP BAR */}
        <div className="bg-black text-white text-xs font-mono py-2 px-4 flex flex-wrap gap-4 xl:gap-8 justify-center items-center border-b-2 border-black w-full shadow-lg">
          <span className="font-bold underline uppercase hidden sm:block">Preview View As:</span>
          <button onClick={() => { setRole('client'); setActiveTab('lineup'); }} className={`uppercase font-bold transition-colors ${role === 'client' ? 'text-[var(--color-base-lime)]' : 'text-gray-400 hover:text-white'}`}>Client</button>
          <button onClick={() => { setRole('artist'); setActiveTab('lineup'); }} className={`uppercase font-bold transition-colors ${role === 'artist' ? 'text-[var(--color-base-lime)]' : 'text-gray-400 hover:text-white'}`}>Artist</button>
          <button onClick={() => { setRole('admin'); setActiveTab('lineup'); }} className={`uppercase font-bold transition-colors ${role === 'admin' ? 'text-[var(--color-base-lime)]' : 'text-gray-400 hover:text-white'}`}>Admin</button>
        </div>

        {/* NEW GLOBAL BRUTALIST HEADER */}
        <header id="application-header" className="bg-[var(--color-base-lime)] border-b-4 border-black w-full">
          <div className="w-full flex-col md:flex-row items-center justify-between p-4 md:p-6 lg:px-8 flex border-b-2 border-black md:border-b-0">
          {/* LEFT SIDE: BASE Title */}
          <div 
            onClick={() => setActiveTab('lineup')}
            className="flex items-baseline gap-3 cursor-pointer"
          >
            <h1 className="text-6xl md:text-8xl font-black font-display uppercase leading-none text-black tracking-tighter">
              BASE
            </h1>
            <span className="text-xl md:text-2xl font-black font-display uppercase text-black tracking-widest hidden sm:inline-block">FESTIVAL</span>
          </div>
          
          {/* RIGHT SIDE: Navigation */}
          <nav className="flex flex-wrap items-center justify-center gap-2 mt-4 md:mt-0 font-mono text-sm md:text-base font-bold uppercase w-full md:w-auto">
            <button
              id="nav-tab-lineup"
              onClick={() => setActiveTab('lineup')}
              className={`px-4 py-2 border-2 border-black transition-all cursor-pointer ${
                activeTab === 'lineup' && !selectedArtist
                  ? 'bg-black text-[var(--color-base-lime)]'
                  : 'text-black bg-white hover:bg-black hover:text-[var(--color-base-lime)]'
              }`}
            >
              Lineup
            </button>
            {role === 'client' && (
              <button
                id="nav-tab-tickets"
                onClick={() => setActiveTab('tickets')}
                className={`px-4 py-2 border-2 border-black transition-all cursor-pointer ${
                  activeTab === 'tickets'
                    ? 'bg-black text-[var(--color-base-lime)]'
                    : 'text-black bg-white hover:bg-black hover:text-[var(--color-base-lime)]'
                }`}
              >
                Tickets {cartMerchItems.length > 0 && `(${cartMerchItems.length})`}
              </button>
            )}
            
            {role === 'artist' && (
              <button
                id="nav-tab-setlist"
                onClick={() => setActiveTab('setlist')}
                className={`px-4 py-2 border-2 border-black transition-all cursor-pointer ${
                  activeTab === 'setlist'
                    ? 'bg-black text-[var(--color-base-lime)]'
                    : 'text-black bg-white hover:bg-black hover:text-[var(--color-base-lime)]'
                }`}
              >
                Setlist
              </button>
            )}

            {role !== 'admin' && (
              <button
                id="nav-tab-merch"
                onClick={() => setActiveTab('merch')}
                className={`px-4 py-2 border-2 border-black transition-all cursor-pointer ${
                  activeTab === 'merch'
                    ? 'bg-black text-[var(--color-base-lime)]'
                    : 'text-black bg-white hover:bg-black hover:text-[var(--color-base-lime)]'
                }`}
              >
                Merch {role === 'artist' && cartMerchItems.length > 0 && `(${cartMerchItems.length})`}
              </button>
            )}
            <button
              id="nav-tab-passes"
              onClick={() => setActiveTab('my-passes')}
              className={`px-4 py-2 border-2 border-black transition-all flex items-center gap-2 cursor-pointer ${
                activeTab === 'my-passes'
                  ? 'bg-black text-[var(--color-base-lime)]'
                  : 'text-black bg-white hover:bg-black hover:text-[var(--color-base-lime)]'
              }`}
            >
              <span>Account</span>
            </button>
          </nav>
        </div>

        {/* Tags line - Visible on lineup */}
        {activeTab === 'lineup' && (
          <div className="flex flex-wrap justify-between items-center font-mono text-xs sm:text-sm font-bold w-full uppercase border-t-2 border-black p-2 bg-white text-black hidden md:flex">
             <span>[collection]</span>
             <span>[self-expression]</span>
             <span>[street style]</span>
             <span>[liberty]</span>
             <span>[urban fashion]</span>
             <span>[individuality]</span>
          </div>
        )}
      </header>
    </div>

      {/* DETAILED CONTENT HUB (Swaps with state) */}
      <main id="view-router-hub" className="flex-grow">
        <AnimatePresence mode="wait">
          {activeTab === 'lineup' && (
            <motion.div
              key="lineup-pane"
              initial={{ opacity: 0, y: 10 }}
              animate={{ opacity: 1, y: 0 }}
              exit={{ opacity: 0, y: -10 }}
              transition={{ duration: 0.25 }}
            >
              <Lineup artists={artists} setArtists={setArtists} onSelectArtist={(art) => setSelectedArtist(art)} onBuyTickets={() => handleBuyTicketsForDay()} role={role} />
            </motion.div>
          )}

          {activeTab === 'setlist' && role === 'artist' && (
            <motion.div
              key="setlist-pane"
              initial={{ opacity: 0, y: 10 }}
              animate={{ opacity: 1, y: 0 }}
              exit={{ opacity: 0, y: -10 }}
              transition={{ duration: 0.25 }}
            >
              <ArtistSetlist />
            </motion.div>
          )}

          {activeTab === 'tickets' && (
            <motion.div
              key="tickets-pane"
              initial={{ opacity: 0, y: 10 }}
              animate={{ opacity: 1, y: 0 }}
              exit={{ opacity: 0, y: -10 }}
              transition={{ duration: 0.25 }}
            >
              <TicketPortal onPurchaseSuccess={handlePurchaseSuccess} cartItems={cartMerchItems} initialTicketType={initialTicketType} initialTicketDay={initialTicketDay} role={role} />
            </motion.div>
          )}

          {activeTab === 'merch' && (
            <motion.div
              key="merch-pane"
              initial={{ opacity: 0, y: 10 }}
              animate={{ opacity: 1, y: 0 }}
              exit={{ opacity: 0, y: -10 }}
              transition={{ duration: 0.25 }}
            >
              <MerchShop onAddToCart={(item) => setCartMerchItems([...cartMerchItems, item])} />
              {role === 'artist' && (
                <div className="border-t-4 border-black mt-8 pt-8 px-4 md:px-8 max-w-5xl mx-auto">
                  <h2 className="text-4xl font-black font-display uppercase mb-6 flex items-center gap-2">
                    <CheckCircle2 className="w-8 h-8 text-[var(--color-base-red)]" /> 
                    Checkout & Shipping
                  </h2>
                  <TicketPortal onPurchaseSuccess={handlePurchaseSuccess} cartItems={cartMerchItems} initialTicketType={initialTicketType} initialTicketDay={initialTicketDay} role={role} />
                </div>
              )}
            </motion.div>
          )}

          {activeTab === 'my-passes' && (
            <motion.div
              key="passes-pane"
              initial={{ opacity: 0, y: 10 }}
              animate={{ opacity: 1, y: 0 }}
              exit={{ opacity: 0, y: -10 }}
              transition={{ duration: 0.25 }}
            >
              <TicketList purchases={purchases} onCancelPurchase={handleReloadPasses} role={role} />
            </motion.div>
          )}
        </AnimatePresence>
      </main>

      {/* POPUP: Artist Wave Detail Modal */}
      {selectedArtist && (
        <ArtistDetailModal
          artist={selectedArtist}
          onBuyTickets={handleBuyTicketsForDay}
          onClose={() => setSelectedArtist(null)}
          role={role}
        />
      )}

      {/* OVERLAY POPUP: Successful Purchase Congratulatory window */}
      <AnimatePresence>
        {successPurchase && (
          <div id="checkout-success-overlay" className="fixed inset-0 z-50 flex items-center justify-center p-4 bg-black/50 backdrop-blur-sm">
            <motion.div
              initial={{ opacity: 0, scale: 0.95 }}
              animate={{ opacity: 1, scale: 1 }}
              exit={{ opacity: 0, scale: 0.95 }}
              className="max-w-md w-full bg-white brutalist-border p-6 text-center brutalist-shadow relative"
            >
              <div className="w-14 h-14 bg-[var(--color-base-lime)] border-2 border-black flex items-center justify-center mx-auto mb-4 brutalist-shadow">
                <CheckCircle2 className="w-8 h-8 text-black" />
              </div>

              <span className="text-xs font-mono tracking-widest uppercase text-black font-bold block mb-1">
                RESERVATION CONFIRMED
              </span>
              <h3 className="text-2xl font-bold font-display text-black mb-2 uppercase">
                Welcome to BASE
              </h3>
              <p className="text-black text-xs leading-relaxed mb-6 font-mono">
                Greetings {successPurchase.attendeeName}, your verification code is <code className="bg-[var(--color-base-lime)] px-1 py-0.5 font-mono select-all font-bold border border-black">{successPurchase.id}</code>. A digital receipt has been dispatched to {successPurchase.attendeeEmail}.
              </p>

              {/* Action layout */}
              <div className="flex flex-col gap-3">
                <button
                  id="view-success-ticket-btn"
                  onClick={() => {
                    setSuccessPurchase(null);
                    setActiveTab('my-passes');
                  }}
                  className="w-full py-3 bg-black text-white font-mono font-bold text-xs uppercase tracking-wider border-2 border-black hover:bg-white hover:text-black transition-colors"
                >
                  Review Access
                </button>
                <button
                  id="close-success-ticket-btn"
                  onClick={() => setSuccessPurchase(null)}
                  className="w-full py-2.5 text-black hover:underline text-xs font-mono uppercase tracking-wider font-bold"
                >
                  Add More Tickets
                </button>
              </div>
            </motion.div>
          </div>
        )}
      </AnimatePresence>

      {/* APPLICATION FOOTER */}
      <footer id="application-footer" className="bg-[var(--color-base-pink)] border-t-2 border-black text-black py-8 text-sm mt-auto relative z-10 w-full overflow-hidden">
        <div className="max-w-7xl mx-auto px-4 md:px-6 grid grid-cols-1 md:grid-cols-4 gap-8">
          
          {/* Col 1: Brand description */}
          <div className="flex flex-col gap-3">
            <div className="flex items-center gap-2">
              <span className="font-extrabold font-display tracking-tight text-black text-2xl uppercase">BASE 2026</span>
            </div>
            <p className="text-xs font-mono font-medium leading-relaxed">
              Expression, freedom, and radical electronic sound gathering.
            </p>
          </div>

          {/* Col 2 */}
          <div className="flex flex-col gap-2 text-xs font-mono font-medium">
            <span className="text-[10px] tracking-wider uppercase text-black font-bold mb-1">[Policy]</span>
            <span className="hover:underline cursor-pointer">Catalog Rights</span>
            <span className="hover:underline cursor-pointer">Ethical Statements</span>
          </div>

          {/* Col 3 */}
          <div className="flex flex-col gap-2 text-xs font-mono font-medium">
            <span className="text-[10px] tracking-wider uppercase text-black font-bold mb-1">[Help]</span>
            <span className="hover:underline cursor-pointer">FAQ</span>
            <span className="hover:underline cursor-pointer">Contact Desk</span>
          </div>

          {/* Col 4 */}
          <div className="flex flex-col gap-2 text-xs font-mono">
            <span className="text-[10px] tracking-wider uppercase text-black font-bold mb-1">[Location]</span>
            <span className="font-medium">Oregon, USA</span>
            <span className="mt-2 text-[10px] leading-tight font-bold">
              © 2026 BASE. ALL RIGHTS RESERVED.
            </span>
          </div>

        </div>
        <div className="w-full text-center mt-8 pt-4 border-t-2 border-black font-mono text-[10px] font-bold uppercase">
          @base.dsgn
        </div>
      </footer>
      
      {/* END WHITE PAPER CONTAINER */}
      </div>
  );
}
