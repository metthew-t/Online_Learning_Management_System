import React from 'react';
import { Play, Clock, Star, Users } from 'lucide-react';
import { motion } from 'framer-motion';
import { Link } from 'react-router-dom';

const CourseCard = ({ course }) => {
    return (
        <Link to={`/courses/${course.id}`}>
            <motion.div
                initial={{ opacity: 0, y: 20 }}
                animate={{ opacity: 1, y: 0 }}
                whileHover={{ y: -4 }}
                className="bg-slate-800/50 border border-slate-700/50 rounded-2xl overflow-hidden hover:border-sky-500/50 transition-all hover:bg-slate-800 group cursor-pointer"
            >
                <div className="h-48 bg-slate-700 relative">
                    <div className="absolute inset-0 bg-gradient-to-t from-slate-900/80 to-transparent" />
                    <div className="absolute bottom-4 left-4 right-4 flex justify-between items-center text-xs font-medium text-white">
                        <span className="px-2 py-1 bg-sky-500 rounded-lg shadow-lg">{course.courseId}</span>
                        <span className="flex items-center gap-1 bg-black/40 backdrop-blur-md px-2 py-1 rounded-lg">
                            <Star size={12} className="text-amber-400 fill-amber-400" />
                            4.8
                        </span>
                    </div>
                    <div className="absolute inset-0 flex items-center justify-center opacity-0 group-hover:opacity-100 transition-opacity">
                        <div className="w-12 h-12 bg-white text-sky-600 rounded-full flex items-center justify-center shadow-2xl scale-75 group-hover:scale-100 transition-transform">
                            <Play fill="currentColor" size={24} />
                        </div>
                    </div>
                </div>

                <div className="p-5">
                    <h3 className="text-lg font-bold text-white mb-2 group-hover:text-sky-400 transition-colors line-clamp-1">
                        {course.courseName}
                    </h3>
                    <p className="text-slate-400 text-sm mb-4 line-clamp-2">
                        Master the fundamentals of {course.courseName} with expert guidance from {course.instructor?.name}.
                    </p>

                    <div className="flex items-center justify-between text-xs text-slate-500 pt-4 border-t border-slate-700/50">
                        <div className="flex items-center gap-3">
                            <span className="flex items-center gap-1">
                                <Clock size={14} />
                                12h 45m
                            </span>
                            <span className="flex items-center gap-1">
                                <Users size={14} />
                                1.2k
                            </span>
                        </div>
                        <span className="text-sky-400 font-bold text-base">$49.99</span>
                    </div>
                </div>
            </motion.div>
        </Link>
    );
};

export default CourseCard;
