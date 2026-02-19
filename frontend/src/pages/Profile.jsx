import React from 'react';
import { useAuth } from '../context/AuthContext';
import { User, Mail, Shield, BookOpen, Award, Calendar } from 'lucide-react';

const Profile = () => {
    const { user } = useAuth();

    if (!user) return null;

    return (
        <div className="space-y-8">
            <header>
                <h1 className="text-3xl font-bold text-white mb-2">My Profile</h1>
                <p className="text-slate-400">Manage your personal information and view your activity.</p>
            </header>

            <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
                {/* User Info Card */}
                <div className="lg:col-span-1 space-y-6">
                    <div className="bg-slate-900 border border-slate-800 rounded-3xl p-6 flex flex-col items-center text-center">
                        <div className="w-24 h-24 bg-gradient-to-br from-sky-400 to-blue-600 rounded-full flex items-center justify-center shadow-2xl mb-4 text-white">
                            <span className="text-3xl font-bold">{user.name.charAt(0)}</span>
                        </div>
                        <h2 className="text-xl font-bold text-white">{user.name}</h2>
                        <span className="px-3 py-1 bg-slate-800 text-slate-400 rounded-full text-xs font-medium mt-2 border border-slate-700">
                            {user.role}
                        </span>

                        <div className="w-full mt-6 space-y-4 text-left">
                            <div className="flex items-center gap-3 text-slate-400 p-3 bg-slate-800/50 rounded-xl">
                                <Mail size={18} />
                                <span className="text-sm truncate">{user.email}</span>
                            </div>
                            <div className="flex items-center gap-3 text-slate-400 p-3 bg-slate-800/50 rounded-xl">
                                <Shield size={18} />
                                <span className="text-sm">ID: {user.userId || 'N/A'}</span>
                            </div>
                        </div>
                    </div>
                </div>

                {/* Activity Stats & Enrolled Courses summary */}
                <div className="lg:col-span-2 space-y-6">
                    <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
                        <div className="bg-slate-900 border border-slate-800 rounded-2xl p-5">
                            <div className="flex items-center gap-3 mb-2 text-sky-400">
                                <BookOpen size={20} />
                                <h3 className="font-semibold">Enrolled</h3>
                            </div>
                            <p className="text-3xl font-bold text-white">4</p>
                            <p className="text-xs text-slate-500">Active Courses</p>
                        </div>
                        <div className="bg-slate-900 border border-slate-800 rounded-2xl p-5">
                            <div className="flex items-center gap-3 mb-2 text-emerald-400">
                                <Award size={20} />
                                <h3 className="font-semibold">Completed</h3>
                            </div>
                            <p className="text-3xl font-bold text-white">12</p>
                            <p className="text-xs text-slate-500">Certificates Earned</p>
                        </div>
                        <div className="bg-slate-900 border border-slate-800 rounded-2xl p-5">
                            <div className="flex items-center gap-3 mb-2 text-amber-400">
                                <Calendar size={20} />
                                <h3 className="font-semibold">Joined</h3>
                            </div>
                            <p className="text-3xl font-bold text-white">2024</p>
                            <p className="text-xs text-slate-500">Member since</p>
                        </div>
                    </div>

                    <div className="bg-slate-900 border border-slate-800 rounded-3xl p-8">
                        <h3 className="text-lg font-bold text-white mb-4">Recent Activity</h3>
                        <div className="space-y-6 relative before:absolute before:left-2 before:top-2 before:bottom-2 before:w-0.5 before:bg-slate-800">
                            {[1, 2, 3].map((item) => (
                                <div key={item} className="relative pl-8">
                                    <div className="absolute left-0 top-1.5 w-4 h-4 bg-slate-900 border-2 border-sky-500 rounded-full box-border" />
                                    <p className="text-slate-300 text-sm">Completed module <span className="text-white font-medium">Introduction to React Hooks</span></p>
                                    <p className="text-xs text-slate-500 mt-1">2 hours ago</p>
                                </div>
                            ))}
                        </div>
                    </div>
                </div>
            </div>
        </div>
    );
};

export default Profile;
