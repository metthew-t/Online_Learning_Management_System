import React from 'react';

class ErrorBoundary extends React.Component {
    constructor(props) {
        super(props);
        this.state = { hasError: false, error: null, errorInfo: null };
    }

    static getDerivedStateFromError(error) {
        // Update state so the next render will show the fallback UI.
        return { hasError: true };
    }

    componentDidCatch(error, errorInfo) {
        // You can also log the error to an error reporting service
        console.error("Uncaught error:", error, errorInfo);
        this.setState({ error, errorInfo });
    }

    render() {
        if (this.state.hasError) {
            // You can render any custom fallback UI
            return (
                <div className="min-h-screen bg-slate-950 flex flex-col items-center justify-center p-6 text-white">
                    <h1 className="text-3xl font-bold text-rose-500 mb-4">Something went wrong.</h1>
                    <div className="bg-slate-900 p-6 rounded-xl border border-slate-800 max-w-2xl w-full overflow-auto">
                        <p className="font-mono text-sm text-rose-300 mb-2">{this.state.error && this.state.error.toString()}</p>
                        <pre className="font-mono text-xs text-slate-500 whitespace-pre-wrap">
                            {this.state.errorInfo && this.state.errorInfo.componentStack}
                        </pre>
                    </div>
                    <button
                        onClick={() => window.location.reload()}
                        className="mt-6 px-6 py-3 bg-sky-600 hover:bg-sky-500 rounded-lg font-medium transition-colors"
                    >
                        Reload Application
                    </button>
                </div>
            );
        }

        return this.props.children;
    }
}

export default ErrorBoundary;
