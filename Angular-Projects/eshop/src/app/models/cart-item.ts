import { IProdcut } from "./product";

export interface ICartItem {
    product: IProdcut;
    quantity: number;
}