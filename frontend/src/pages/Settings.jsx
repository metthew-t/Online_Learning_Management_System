import React, { useState } from 'react';
import { User, Lock, Bell, Moon, LogOut, ChevronRight } from 'lucide-react';
import { useAuth } from '../context/AuthContext';

const Settings = () => {
    const { user, logout } = useAuth();
    const [activeTab, setActiveTab] = useState('account');

    const tabs = [
        { id: 'account', label: 'Account', icon: User },
        { id: 'security', label: 'Security', icon: Lock },
        { id: 'notifications', label: 'Notifications', icon: Bell },
    ];

    return (
        <div className="space-y-8">
            <header>
                <h1 className="text-3xl font-bold text-white mb-2">Settings</h1>
                <p className="text-slate-400">Manage your account preferences and configurations.</p>
            </header>

            <div className="flex flex-col lg:flex-row gap-8">
                {/* Sidebar Navigation */}
                <div className="w-full lg:w-64 space-y-2">
                    {tabs.map((tab) => (
                        <button
                            key={tab.id}
                            onClick={() => setActiveTab(tab.id)}
                            className={`w-full flex items-center gap-3 px-4 py-3 rounded-xl transition-all ${activeTab === tab.id
                                    ? 'bg-sky-500/10 text-sky-400 font-medium'
                                    : 'text-slate-400 hover:bg-slate-800/50 hover:text-white'
                                }`}
                        >
                            <tab.icon size={18} />
                            {tab.label}
                            {activeTab === tab.id && <ChevronRight size={16} className="ml-auto" />}
                        </button>
                    ))}

                    <div className="pt-4 mt-4 border-t border-slate-800">
                        <button
                            onClick={logout}
                            className="w-full flex items-center gap-3 px-4 py-3 rounded-xl text-rose-400 hover:bg-rose-500/10 transition-all font-medium"
                        >
                            <LogOut size={18} />
                            Sign Out
                        </button>
                    </div>
                </div>

                {/* Content Area */}
                <div className="flex-1 bg-slate-900 border border-slate-800 rounded-3xl p-8">
                    {activeTab === 'account' && (
                        <div className="space-y-6">
                            <h2 className="text-xl font-bold text-white border-b border-slate-800 pb-4">Account Information</h2>
                            <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
                                <div className="space-y-2">
                                    <label className="text-sm text-slate-400">Full Name</label>
                                    <input type="text" defaultValue={user?.name} className="w-full bg-slate-950 border border-slate-800 rounded-xl px-4 py-3 text-white focus:outline-none focus:border-sky-500" />
                                </div>
                                <div className="space-y-2">
                                    <label className="text-sm text-slate-400">Email Address</label>
                                    <input type="email" defaultValue={user?.email} className="w-full bg-slate-950 border border-slate-800 rounded-xl px-4 py-3 text-white focus:outline-none focus:border-sky-500" />
                                </div>
                                <div className="space-y-2">
                                    <label className="text-sm text-slate-400">User ID</label>
                                    <input type="text" defaultValue={user?.userId} disabled className="w-full bg-slate-950/50 border border-slate-800 rounded-xl px-4 py-3 text-slate-500 cursor-not-allowed" />
                                </div>
                            </div>
                            <div className="pt-4">
                                <button className="px-6 py-3 bg-sky-500 hovered:bg-sky-600 text-white font-medium rounded-xl transition-colors">
                                    Save Changes
                                </button>
                            </div>
                        </div>
                    )}

                    {activeTab === 'security' && (
                        <div className="space-y-6">
                            <h2 className="text-xl font-bold text-white border-b border-slate-800 pb-4">Security Settings</h2>
                            <div className="space-y-4">
                                <div className="space-y-2">
                                    <label className="text-sm text-slate-400">Current Password</label>
                                    <input type="password" placeholder="••••••••" className="w-full bg-slate-950 border border-slate-800 rounded-xl px-4 py-3 text-white focus:outline-none focus:border-sky-500" />
                                </div>
                                <div className="space-y-2">
                                    <label className="text-sm text-slate-400">New Password</label>
                                    <input type="password" placeholder="••••••••" className="w-full bg-slate-950 border border-slate-800 rounded-xl px-4 py-3 text-white focus:outline-none focus:border-sky-500" />
                                </div>
                                <button className="px-6 py-3 bg-sky-500 hovered:bg-sky-600 text-white font-medium rounded-xl transition-colors mt-2">
                                    Update Password
                                </button>
                            </div>
                        </div>
                    )}

                    {activeTab === 'notifications' && (
                        <div className="space-y-6">
                            <h2 className="text-xl font-bold text-white border-b border-slate-800 pb-4">Notification Preferences</h2>
                            <div className="space-y-4">
                                {['Email Notifications', 'Push Notifications', 'Course Updates', 'Promotional Emails'].map((item) => (
                                    <div key={item} className="flex items-center justify-between p-4 bg-slate-950 rounded-xl border border-slate-800">
                                        <span className="text-white font-medium">{item}</span>
                                        <div className="w-12 h-6 bg-sky-500 rounded-full relative cursor-pointer">
                                            <div className="absolute right-1 top-1 w-4 h-4 bg-white rounded-full shadow-sm" />
                                        </div>
                                    </div>
                                ))}
                            </div>
                        </div>
                    )}
                </div>
            </div>
        </div>
    );
};

export default Settings;
