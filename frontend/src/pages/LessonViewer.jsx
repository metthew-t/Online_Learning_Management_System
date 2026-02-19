import React, { useState } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { Play, CheckCircle, ChevronLeft, Menu } from 'lucide-react';

const LessonViewer = () => {
    const { courseId, lectureId } = useParams();
    const navigate = useNavigate();
    const [sidebarOpen, setSidebarOpen] = useState(true);

    // Mock data - in real app would fetch from API
    const modules = [
        {
            id: 1, title: 'Getting Started', lessons: [
                { id: 1, title: 'Introduction to the Course', duration: '5:20' },
                { id: 2, title: 'Setting up your Environment', duration: '12:15' },
            ]
        },
        {
            id: 2, title: 'Core Concepts', lessons: [
                { id: 3, title: 'Understanding the Basics', duration: '15:30' },
                { id: 4, title: 'Deep Dive into Logic', duration: '22:10' },
            ]
        }
    ];

    return (
        <div className="flex h-screen bg-slate-950 overflow-hidden">
            {/* Sidebar */}
            <div className={`fixed inset-y-0 left-0 z-50 w-80 bg-slate-900 border-r border-slate-800 transform transition-transform duration-300 ${sidebarOpen ? 'translate-x-0' : '-translate-x-full'} md:relative md:translate-x-0`}>
                <div className="h-full flex flex-col">
                    <div className="p-4 border-b border-slate-800 flex items-center gap-3">
                        <button onClick={() => navigate('/courses')} className="p-2 hover:bg-slate-800 rounded-lg text-slate-400 hover:text-white transition-colors">
                            <ChevronLeft size={20} />
                        </button>
                        <h2 className="font-bold text-white truncate">Course Content</h2>
                    </div>

                    <div className="flex-1 overflow-y-auto p-4 space-y-6">
                        {modules.map((module) => (
                            <div key={module.id}>
                                <h3 className="text-xs font-bold text-slate-500 uppercase tracking-wider mb-3">{module.title}</h3>
                                <div className="space-y-1">
                                    {module.lessons.map((lesson) => (
                                        <button
                                            key={lesson.id}
                                            onClick={() => navigate(`/learn/${courseId}/lecture/${lesson.id}`)}
                                            className={`w-full flex items-center gap-3 p-3 rounded-lg text-left transition-colors ${parseInt(lectureId) === lesson.id
                                                    ? 'bg-sky-500/10 text-sky-400 border border-sky-500/20'
                                                    : 'text-slate-400 hover:bg-slate-800 hover:text-slate-200'
                                                }`}
                                        >
                                            <div className="w-6 h-6 rounded-full border border-current flex items-center justify-center flex-shrink-0">
                                                {parseInt(lectureId) > lesson.id ? <CheckCircle size={14} /> : <Play size={10} fill="currentColor" />}
                                            </div>
                                            <div className="min-w-0">
                                                <p className="text-sm font-medium truncate">{lesson.title}</p>
                                                <p className="text-xs opacity-70">{lesson.duration}</p>
                                            </div>
                                        </button>
                                    ))}
                                </div>
                            </div>
                        ))}
                    </div>
                </div>
            </div>

            {/* Main Content */}
            <div className="flex-1 flex flex-col min-w-0">
                <header className="h-16 bg-slate-900/50 border-b border-slate-800 flex items-center justify-between px-6 backdrop-blur-md">
                    <button onClick={() => setSidebarOpen(!sidebarOpen)} className="md:hidden p-2 text-slate-400">
                        <Menu size={24} />
                    </button>
                    <h1 className="text-lg font-bold text-white truncate">Introduction to the Course</h1>
                    <div className="w-8" /> {/* Spacer */}
                </header>

                <main className="flex-1 overflow-y-auto p-6 md:p-10 flex flex-col items-center">
                    <div className="w-full max-w-4xl space-y-8">
                        <div className="aspect-video bg-black rounded-2xl overflow-hidden shadow-2xl border border-slate-800 relative group">
                            {/* Video Placeholder */}
                            <div className="absolute inset-0 flex items-center justify-center bg-slate-900">
                                <div className="w-20 h-20 bg-sky-500 rounded-full flex items-center justify-center shadow-2xl scale-90 group-hover:scale-100 transition-transform cursor-pointer">
                                    <Play fill="white" className="text-white ml-2" size={32} />
                                </div>
                            </div>
                            <div className="absolute bottom-0 left-0 right-0 p-4 bg-gradient-to-t from-black/80 to-transparent">
                                <div className="h-1 bg-slate-700 rounded-full overflow-hidden">
                                    <div className="h-full w-1/3 bg-sky-500" />
                                </div>
                                <div className="flex justify-between mt-2 text-xs font-medium text-white">
                                    <span>2:15</span>
                                    <span>5:20</span>
                                </div>
                            </div>
                        </div>

                        <div className="space-y-4">
                            <h2 className="text-2xl font-bold text-white">Lesson Overview</h2>
                            <p className="text-slate-400 leading-relaxed">
                                In this lesson, we will cover the fundamental concepts required to understand the rest of the course. We'll start by setting up our development environment and then move on to basic syntax and structure. By the end of this video, you will be ready to write your first program.
                            </p>
                        </div>
                    </div>
                </main>
            </div>
        </div>
    );
};

export default LessonViewer;
