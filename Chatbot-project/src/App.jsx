import { useState } from 'react';

import { ChatField } from './components/ChatField';
import { ChatComponent } from './components/ChatComponent';
import './App.css'

function App() {
   //sharing state using props
        const [chatMessages, setChatMessages]  = useState([]);
        
        return (
          <div className="app-container">
            {chatMessages.length === 0
              ? <p className="welcome-text">Welcome to the chatbot project! Send a message using the textbox below</p> 
              : <></>}
            <ChatComponent
              chatMessages={chatMessages} 
            />
            <ChatField 
              chatMessages={chatMessages} 
              setChatMessages={setChatMessages} 
            />
          </div>
        );
}

export default App
