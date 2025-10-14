import axios from 'axios';
import { useState, useEffect } from 'react';
import { CheckoutHeader } from './CheckoutHeader';
import { OrderSummary } from './OrderSummary';
import { PaymentSummary } from './PaymentSummary';
import './CheckoutPage.css';

export function CheckoutPage({ cart, loadCart }){

    //const [cart, setCart] = useState(initialCart);

    const[deliveryOptions, setDeliveryOptions] = useState([]);
    const[paymentSummary, setPaymentSummary] = useState(null);

    useEffect(() => {

      axios.get('/api/delivery-options?expand=estimatedDeliveryTime').then((response) => {
        setDeliveryOptions(response.data);
      });

      axios.get('/api/4').then((response) => {
        setPaymentSummary(response.data);
      });

    }, [cart]);

    // function handleDeliveryOptionChange(productId, newDeliveryOptionId) {
    //   // 1. Update cart locally
    //   const updatedCart = cart.map((item) =>
    //     item.productId === productId
    //       ? { ...item, deliveryOptionId: newDeliveryOptionId }
    //       : item
    //   );
    //   setCart(updatedCart);

    //   // 2. Send POST request to backend to update delivery option and fetch updated summary
    //   axios.post('/api/4/update-delivery-option', {
    //     productId,
    //     deliveryOptionId: newDeliveryOptionId
    //   }).then(() => {
    //     // 3. Re-fetch updated payment summary
    //     axios.get('/api/4').then((response) => {
    //       setPaymentSummary(response.data);
    //     });
    //   });
    // }



    return (
      <>
       <title>Checkout</title>
       <link rel="icon" type="image/svg+xml" href="cart-favicon.png" />
      
       <CheckoutHeader />

        <div className="checkout-page">
          <div className="page-title">Review your order</div>

          <div className="checkout-grid">

            <OrderSummary cart={cart} deliveryOptions={deliveryOptions} loadCart={loadCart} />

            <PaymentSummary paymentSummary={paymentSummary} loadCart={loadCart} />

          </div>


        </div>



      </>
    );
}