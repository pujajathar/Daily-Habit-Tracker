import "./App.css";

function App() {
    return (
        <div className="app-container">
            <header className="app-header">
                <h1>Daily Habit Tracker</h1>
                <p>Build good habits, one day at a time!</p>

                <section className="habit-form-section">
                    <h2>Add a New Habit</h2>

                    <form>
                        <input
                            type="text"
                            placeholder="Enter habit name"
                        />

                        <input
                            type="text"
                            placeholder="Enter habit description"
                        />

                        <button type="submit">Add Habit</button>
                    </form>
                </section>
            </header>
        </div>
    );
}

export default App;