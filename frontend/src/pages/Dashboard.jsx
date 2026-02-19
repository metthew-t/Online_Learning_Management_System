import React, { useState, useEffect } from 'react';
import ErrorBoundary from '../components/ErrorBoundary';
import axios from 'axios';
import CourseCard from '../components/CourseCard';
import { motion } from 'framer-motion';
import { Search, SlidersHorizontal } from 'lucide-react';

const Dashboard = () => {
    const [courses, setCourses] = useState([]);
    const [filteredCourses, setFilteredCourses] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);
    const [searchTerm, setSearchTerm] = useState('');
    const [showFilters, setShowFilters] = useState(false);

    useEffect(() => {
        const fetchCourses = async () => {
            try {
                const res = await axios.get(`${import.meta.env.VITE_API_BASE_URL}/api/v1/courses`);
                if (Array.isArray(res.data)) {
                    setCourses(res.data);
                    setFilteredCourses(res.data);
                    setError(null);
                } else {
                    console.error("API did not return an array:", res.data);
                    setCourses([]);
                    setFilteredCourses([]);
                    setError("Invalid data format received from server.");
                }
            } catch (err) {
                console.error('Error fetching courses', err);
                setError(err.message || "Failed to load courses.");
            } finally {
                setLoading(false);
            }
        };
        fetchCourses();
    }, []);

    useEffect(() => {
        const results = courses.filter(course =>
            course.courseName.toLowerCase().includes(searchTerm.toLowerCase()) ||
            course.courseShortDescription?.toLowerCase().includes(searchTerm.toLowerCase())
        );
        setFilteredCourses(results);
    }, [searchTerm, courses]);

    return (
        <div className="space-y-10">
            <header className="flex flex-col md:flex-row md:items-end justify-between gap-6">
                <div>
                    <h1 className="text-3xl font-bold text-white mb-2">Explore Courses</h1>
                    <p className="text-slate-400">Expand your knowledge with our selected expert-led courses.</p>
                </div>

                <div className="flex items-center gap-3">
                    <div className="relative group">
                        <Search className="absolute left-3 top-1/2 -translate-y-1/2 text-slate-500 group-focus-within:text-sky-400 transition-colors" size={18} />
                        <input
                            type="text"
                            placeholder="Quick search..."
                            value={searchTerm}
                            onChange={(e) => setSearchTerm(e.target.value)}
                            className="bg-slate-800 border-slate-700 text-slate-300 rounded-xl py-2 pl-10 pr-4 text-sm focus:outline-none focus:ring-2 focus:ring-sky-500/20 focus:border-sky-500 transition-all w-64"
                        />
                    </div>
                    <button
                        onClick={() => setShowFilters(!showFilters)}
                        className={`flex items-center gap-2 px-4 py-2 border rounded-xl transition-all text-sm font-medium ${showFilters ? 'bg-sky-500/10 border-sky-500 text-sky-400' : 'bg-slate-800 border-slate-700 text-slate-300 hover:bg-slate-700'
                            }`}
                    >
                        <SlidersHorizontal size={18} />
                        Filters
                    </button>
                </div>
            </header>

            {showFilters && (
                <motion.div
                    initial={{ height: 0, opacity: 0 }}
                    animate={{ height: 'auto', opacity: 1 }}
                    className="p-6 bg-slate-900/50 border border-slate-800 rounded-2xl overflow-hidden"
                >
                    <div className="flex flex-wrap gap-4">
                        {['All Categories', 'Programming', 'Design', 'Business', 'Marketing'].map(cat => (
                            <button
                                key={cat}
                                className="px-4 py-2 bg-slate-800 rounded-lg text-sm text-slate-400 hover:text-white transition-colors"
                            >
                                {cat}
                            </button>
                        ))}
                    </div>
                </motion.div>
            )}

            {error && (
                <div className="bg-rose-500/10 border border-rose-500/20 text-rose-400 p-4 rounded-xl">
                    <p className="font-bold">Error loading courses:</p>
                    <p>{error}</p>
                </div>
            )}

            {loading ? (
                <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-8">
                    {[1, 2, 3, 4, 5, 6].map((i) => (
                        <div key={i} className="h-80 bg-slate-800/40 rounded-2xl animate-pulse" />
                    ))}
                </div>
            ) : (
                <motion.div
                    layout
                    className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-8"
                >
                    {filteredCourses.length > 0 ? (
                        filteredCourses.map((course) => (
                            <CourseCard key={course.id} course={course} />
                        ))
                    ) : (
                        <div className="col-span-full py-20 flex flex-col items-center text-slate-500 bg-slate-800/20 rounded-3xl border border-dashed border-slate-700">
                            <p className="text-lg">No courses available at the moment.</p>
                            <p className="text-sm mt-1">Check back later or check if your backend is running.</p>
                        </div>
                    )}
                </motion.div>
            )}
        </div>
    );
};

export default Dashboard;
