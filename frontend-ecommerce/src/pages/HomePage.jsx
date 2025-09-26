import axios from 'axios';
import './HomePage.css';
import { Header } from '../components/Header';
import { useState, useEffect } from 'react';
export function HomePage(){

    const [products, setProducts] = useState([]);

    useEffect(()=>{
        axios.get('http://localhost:3000/api/products').then((response) => {
            setProducts(response.data);
        });
    }, []);

    return (
        <>

            <title>Ecommerce project</title>
            
            <Header />

            <div className="home-page">
            <div className="products-grid">
                {products.map((oneProduct) => {
                    return(
                        
                        <div key={oneProduct.id} className="product-container">
                            <div className="product-image-container">
                                <img className="product-image"
                                src={oneProduct.image} />
                            </div>

                            <div className="product-name limit-text-to-2-lines">
                                {oneProduct.name}
                            </div>

                            <div className="product-rating-container">
                                <img className="product-rating-stars"
                                src={`images/ratings/rating-${oneProduct.rating.stars * 10}.png`} />
                                <div className="product-rating-count link-primary">
                                {oneProduct.rating.count}
                                </div>
                            </div>

                            <div className="product-price">
                                ${(oneProduct.priceCents/100).toFixed(2)}
                            </div>

                            <div className="product-quantity-container">
                                <select>
                                <option value="1">1</option>
                                <option value="2">2</option>
                                <option value="3">3</option>
                                <option value="4">4</option>
                                <option value="5">5</option>
                                <option value="6">6</option>
                                <option value="7">7</option>
                                <option value="8">8</option>
                                <option value="9">9</option>
                                <option value="10">10</option>
                                </select>
                            </div>

                            <div className="product-spacer"></div>

                            <div className="added-to-cart">
                                <img src="images/icons/checkmark.png" />
                                Added
                            </div>

                            <button className="add-to-cart-button button-primary">
                                Add to Cart
                            </button>
                        </div>
                        
                    );
                    
                })}


            </div>
            </div>

        </>
    );
}