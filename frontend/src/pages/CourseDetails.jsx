import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import axios from 'axios';
import { Play, CheckCircle, Clock, Users, BookOpen, AlertCircle } from 'lucide-react';
import { useAuth } from '../context/AuthContext';

const CourseDetails = () => {
    const { courseId } = useParams();
    const navigate = useNavigate();
    const { user } = useAuth();
    const [course, setCourse] = useState(null);
    const [isEnrolled, setIsEnrolled] = useState(false);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        const fetchData = async () => {
            try {
                const requests = [axios.get(`${import.meta.env.VITE_API_BASE_URL}/api/v1/courses/${courseId}`)];

                // Only check enrollment status for students
                if (user && user.role === 'ROLE_STUDENT') {
                    requests.push(axios.get(`${import.meta.env.VITE_API_BASE_URL}/api/v1/enrollment/${courseId}/status`));
                }

                const responses = await Promise.all(requests);
                const courseRes = responses[0];
                setCourse(courseRes.data);

                if (responses.length > 1) {
                    setIsEnrolled(responses[1].data.enrolled);
                }
            } catch (err) {
                console.error("Error fetching course details", err);
            } finally {
                setLoading(false);
            }
        };
        if (user) {
            fetchData();
        }
    }, [courseId, user]);

    const handleEnroll = async () => {
        try {
            await axios.post(`${import.meta.env.VITE_API_BASE_URL}/api/v1/enrollment/${courseId}`);
            setIsEnrolled(true);
        } catch (err) {
            console.error("Enrollment failed", err);
            alert("Failed to enroll. Please try again.");
        }
    };
    if (loading) return <div className="text-white text-center mt-20">Loading course details...</div>;
    if (!course) return <div className="text-white text-center mt-20">Course not found.</div>;

    return (
        <div className="space-y-8">
            <div className="relative h-80 rounded-3xl overflow-hidden">
                <div className="absolute inset-0 bg-gradient-to-r from-slate-900 to-transparent z-10" />
                <div className="absolute inset-0 bg-slate-800" /> {/* Placeholder for image */}
                <div className="absolute bottom-0 left-0 p-8 z-20 max-w-2xl">
                    <span className="px-3 py-1 bg-sky-500 text-white rounded-full text-xs font-bold mb-4 inline-block">
                        {course.courseId}
                    </span>
                    <h1 className="text-4xl font-bold text-white mb-4">{course.courseName}</h1>
                    <div className="flex items-center gap-6 text-slate-300 text-sm">
                        <span className="flex items-center gap-2"><Users size={16} /> 1,234 Students</span>
                        <span className="flex items-center gap-2"><Clock size={16} /> 12h 45m</span>
                        <span className="flex items-center gap-2"><BookOpen size={16} /> 8 Modules</span>
                    </div>
                </div>
            </div>

            <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
                <div className="lg:col-span-2 space-y-8">
                    <section>
                        <h2 className="text-2xl font-bold text-white mb-4">About this Course</h2>
                        <p className="text-slate-400 leading-relaxed">
                            Master the fundamentals of {course.courseName}. This comprehensive course allows you to learn at your own pace, covering everything from basic concepts to advanced techniques. Perfect for beginners and intermediate learners looking to upskill.
                        </p>
                    </section>

                    <section>
                        <h2 className="text-2xl font-bold text-white mb-4">Course Content</h2>
                        <div className="space-y-3">
                            {[1, 2, 3, 4].map((module) => (
                                <div key={module} className="bg-slate-900 border border-slate-800 p-4 rounded-xl flex items-center justify-between group hover:border-sky-500/30 transition-colors">
                                    <div className="flex items-center gap-4">
                                        <div className="w-10 h-10 bg-slate-800 rounded-lg flex items-center justify-center text-slate-400 group-hover:text-sky-400">
                                            <Play size={20} fill="currentColor" />
                                        </div>
                                        <div>
                                            <h4 className="text-white font-medium">Module {module}: Fundamental Concepts</h4>
                                            <p className="text-xs text-slate-500">3 Lessons • 45 mins</p>
                                        </div>
                                    </div>
                                    {isEnrolled ? (
                                        <CheckCircle size={20} className="text-emerald-500" />
                                    ) : (
                                        <LockIcon />
                                    )}
                                </div>
                            ))}
                        </div>
                    </section>
                </div>

                <div className="lg:col-span-1">
                    <div className="bg-slate-900 border border-slate-800 rounded-3xl p-6 sticky top-8">
                        <div className="text-3xl font-bold text-white mb-2">$49.99</div>
                        <p className="text-slate-500 text-sm mb-6">One-time payment for lifetime access</p>

                        {isEnrolled ? (
                            <button
                                onClick={() => navigate(`/learn/${courseId}/lecture/1`)}
                                className="w-full py-4 bg-emerald-500 hover:bg-emerald-600 text-white font-bold rounded-xl transition-all shadow-lg shadow-emerald-500/20 mb-4"
                            >
                                Continue Learning
                            </button>
                        ) : (
                            <button
                                onClick={handleEnroll}
                                className="w-full py-4 bg-sky-500 hover:bg-sky-600 text-white font-bold rounded-xl transition-all shadow-lg shadow-sky-500/20 mb-4"
                            >
                                Enroll Now
                            </button>
                        )}

                        <div className="space-y-3 mt-6 pt-6 border-t border-slate-800">
                            <div className="flex items-center gap-3 text-slate-400 text-sm">
                                <CheckCircle size={16} className="text-emerald-500" />
                                <span>Full lifetime access</span>
                            </div>
                            <div className="flex items-center gap-3 text-slate-400 text-sm">
                                <CheckCircle size={16} className="text-emerald-500" />
                                <span>Certificate of completion</span>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div >
    );
};

const LockIcon = () => (
    <svg xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round" className="text-slate-600"><rect x="3" y="11" width="18" height="11" rx="2" ry="2"></rect><path d="M7 11V7a5 5 0 0 1 10 0v4"></path></svg>
);

export default CourseDetails;
