import { useCallback, useState } from 'react';
import './App.css';
import Game from './game/Game';
import my_state from './components/my_state';
import ScoreController from './controller/ScoreController';
import { buildQuestions } from './model/questions';

const newController = () => new ScoreController(buildQuestions(), my_state);

function App() {
  const [controller, setController] = useState(newController);

  // a new controller re-rolls the random question and remounts the game
  const restart = useCallback(() => {
    my_state.zeroScore();
    setController(newController());
  }, []);

  return (
    <div className="App">
      <Game controller={controller} onRestart={restart} />
    </div>
  );
}

export default App;
