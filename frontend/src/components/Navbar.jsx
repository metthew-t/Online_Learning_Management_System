import React, { useState } from 'react';
import { Bell, Search, User, CheckCircle, MessageSquare, AlertCircle } from 'lucide-react';
import { motion, AnimatePresence } from 'framer-motion';

const Navbar = ({ user }) => {
    const [showNotifications, setShowNotifications] = useState(false);

    const notifications = [
        { id: 1, type: 'success', text: 'Course "Spring Boot Masterclass" enrolled successfully!', time: '2 mins ago', icon: CheckCircle, color: 'text-emerald-500' },
        { id: 2, type: 'message', text: 'Dr. Dan Tola sent a new course material.', time: '1 hour ago', icon: MessageSquare, color: 'text-sky-500' },
        { id: 3, type: 'alert', text: 'Your subscription is expiring soon.', time: '5 hours ago', icon: AlertCircle, color: 'text-amber-500' },
    ];

    return (
        <div className="h-16 border-b border-slate-800 bg-slate-900/50 backdrop-blur-xl sticky top-0 z-50 px-8 flex items-center justify-between">
            <div className="relative w-96">
                <Search className="absolute left-3 top-1/2 -translate-y-1/2 text-slate-500" size={18} />
                <input
                    type="text"
                    placeholder="Search courses, lessons..."
                    className="w-full bg-slate-800 border-slate-700 text-slate-300 rounded-full py-2 pl-10 pr-4 text-sm focus:outline-none focus:ring-2 focus:ring-sky-500/20 focus:border-sky-500 transition-all"
                />
            </div>

            <div className="flex items-center gap-6">
                <div className="relative">
                    <button
                        onClick={() => setShowNotifications(!showNotifications)}
                        className={`relative p-2 transition-colors ${showNotifications ? 'text-sky-400' : 'text-slate-400 hover:text-white'}`}
                    >
                        <Bell size={20} />
                        <span className="absolute top-2 right-2 w-2 h-2 bg-rose-500 rounded-full border-2 border-slate-900"></span>
                    </button>

                    <AnimatePresence>
                        {showNotifications && (
                            <>
                                <div
                                    className="fixed inset-0 z-40"
                                    onClick={() => setShowNotifications(false)}
                                />
                                <motion.div
                                    initial={{ opacity: 0, y: 10, scale: 0.95 }}
                                    animate={{ opacity: 1, y: 0, scale: 1 }}
                                    exit={{ opacity: 0, y: 10, scale: 0.95 }}
                                    className="absolute right-0 mt-4 w-80 bg-slate-900 border border-slate-800 rounded-2xl shadow-2xl z-50 overflow-hidden"
                                >
                                    <div className="p-4 border-b border-slate-800 flex items-center justify-between">
                                        <h3 className="font-bold text-white">Notifications</h3>
                                        <span className="text-xs text-slate-500">Mark all as read</span>
                                    </div>
                                    <div className="max-h-[400px] overflow-y-auto">
                                        {notifications.map((n) => (
                                            <div key={n.id} className="p-4 border-b border-slate-800 hover:bg-slate-800/50 transition-colors cursor-pointer group">
                                                <div className="flex gap-4">
                                                    <div className={`mt-1 ${n.color}`}>
                                                        <n.icon size={18} />
                                                    </div>
                                                    <div className="space-y-1">
                                                        <p className="text-sm text-slate-300 group-hover:text-white transition-colors">{n.text}</p>
                                                        <p className="text-xs text-slate-500">{n.time}</p>
                                                    </div>
                                                </div>
                                            </div>
                                        ))}
                                    </div>
                                    <div className="p-3 text-center border-t border-slate-800">
                                        <button className="text-sm text-sky-400 font-medium hover:text-sky-300 transition-colors">
                                            View all activity
                                        </button>
                                    </div>
                                </motion.div>
                            </>
                        )}
                    </AnimatePresence>
                </div>

                <div className="flex items-center gap-3 pl-6 border-l border-slate-800">
                    <div className="text-right hidden sm:block">
                        <p className="text-sm font-semibold text-white">{user?.name || 'Guest'}</p>
                        <p className="text-xs text-slate-500 capitalize">{user?.role?.replace('ROLE_', '').toLowerCase() || 'Visitor'}</p>
                    </div>
                    <div className="w-10 h-10 rounded-full bg-gradient-to-br from-sky-400 to-blue-600 flex items-center justify-center border-2 border-slate-800 shadow-xl">
                        <User className="text-white" size={20} />
                    </div>
                </div>
            </div>
        </div>
    );
};

export default Navbar;
