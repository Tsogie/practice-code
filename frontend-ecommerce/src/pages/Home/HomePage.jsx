import axios from 'axios';
import { useState, useEffect } from 'react';
import './HomePage.css';
import { Header } from '../../components/Header';
import { ProductGrid } from './ProductGrid';

export function HomePage(){

    const [products, setProducts] = useState([]);
    const [cart, setCart] = useState([]);

    useEffect(()=>{
        axios.get('http://localhost:3000/api/products').then((response) => {
            setProducts(response.data);
        });

        axios.get('http://localhost:3000/api/products/cart-items').then((response) => {
            setCart(response.data);
        });
    }, []);

    return (
        <>

            <title>Ecommerce project</title>
            
            <Header cart={cart}/>

            <div className="home-page">

            <ProductGrid products={products}/>

            </div>

        </>
    );
}