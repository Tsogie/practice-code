import RobotProfileImage from '../assets/robot.png';
import UserProfileImage from '../assets/user.png';
import './ChatMessage.css';
      
export function ChatMessage(props){
//this is shorter shortcut
//function ChatMessage({ message, sender})
//this is shortcut for below  2 lines 
// const { message, sender } = props;
const sender = props.sender;
const message = props.message;

return(
    <div className={
    sender === 'user' 
    ? 'chat-message-user'
    : 'chat-message-robot'
    }>
    <br />

    {sender === 'robot' && (
        <img className="chat-message-profile" src={RobotProfileImage} />
    )}
    <div className="chat-message-text">
        {message}
    </div>
    

    {sender === 'user' && (
        <img className="chat-message-profile" src={UserProfileImage} />
    )}
    </div>
);
}
