 
 import {useRef, useEffect} from 'react';
 import { ChatMessage } from './ChatMessage';
 import './ChatComponent.css';

 export function ChatComponent({chatMessages}){
        //1.Saving objects to array
        //get the text from text box using react feature is recommended

        // const [chatMessages, setChatMessages]  = React.useState([
        //   {
        //     message: 'hello chatbot',
        //     sender: 'user',
        //     id: 'id1'
        //   },
        //   {
        //     message: 'hi how can i help you',
        //     sender: 'robot',
        //     id: 'id2'
        //   }
        // ]);

        //array destructuring
        // const [chatMessages, setChatMessages] = stateArray;
        // const chatMessages = stateArray[0];
        // const setChatMessages = stateArray[1];
        
        
        //2.Generating html for each object
        //using array-map hiine. each value of array, convert it into chatMessage components
        //returning one fragment consists of 4 ChatMessage components, each is in one div
       
        //use Effect will run every time, parent component created or updated
        //dependency array- controls when use effect run
        //getting messages container using useRef instead DOM, to scroll automatically when chat 
        //length reaches full screen
        const chatMessagesRef = useRef(null);
       

        useEffect(()=>{
          const containerElem = chatMessagesRef.current;
          if(containerElem){
            containerElem.scrollTop = containerElem.scrollHeight;
          }
        }, [chatMessages]);

        return(
          //giving ref prop to this container
          <div className="chat-messages-container" ref={chatMessagesRef}>
            {chatMessages.map((chatMess) => {
              return(
                <ChatMessage 
                  message={chatMess.message} 
                  sender={chatMess.sender}
                  time={chatMess.time}
                  key={chatMess.id}
                />
              );
            })}
          </div>
        );
      }