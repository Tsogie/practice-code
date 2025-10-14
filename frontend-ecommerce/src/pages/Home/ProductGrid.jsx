import { Product } from "./Product";

export function ProductGrid({ products, loadCart }){

    return (

        <div className="products-grid">
            {products.map((oneProduct) => {
                
                return( 
                <Product key={oneProduct.id} oneProduct={oneProduct} loadCart={loadCart}/>                    
                );
                
            })}

        </div>
    );
}