import {useState} from 'react';
import {Chatbot} from 'supersimpledev';
import dayjs from 'dayjs';
import './ChatField.css';

export function ChatField({chatMessages, setChatMessages}){

        const [inputText, setInputText] = useState('');

        function saveInputText(event){
         setInputText(event.target.value);
        }
        function handleKeyDown(event){
          if(event.key === 'Enter')
          sendMessage();
          else if(event.key === 'Escape')
          setInputText('');
        }

        //lifting the state up to outer component to share the resources.
        //app component-> chat input component, chat messages component.
        function sendMessage(){
          const newChatMessages = [
            ...chatMessages, 
            {
              message: inputText,
              sender: 'user',
              id: crypto.randomUUID(),
              time: dayjs().valueOf()
            }];
          
          setChatMessages(newChatMessages);

          //using chatbox external library to get response from chatbot
          const response = Chatbot.getResponse(inputText);
        

          setChatMessages([
            ...newChatMessages, 
            {
              message: response,
              sender: 'robot',
              id: crypto.randomUUID(),
              time: dayjs().valueOf()
            }]);

          setInputText('');
        }
       
        return( 
          <div className="chat-input-container">
            <input 
              className="chat-input"
              placeholder="Enter a message to ChatBot" 
              size="30" 
              onChange={saveInputText}
              onKeyDown={handleKeyDown} 
              value={inputText}/>
            <button className="send-button" onClick={sendMessage}>Enter</button>
          </div>
        );
      }
