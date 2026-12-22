import { Pipe, PipeTransform } from "@angular/core";

@Pipe({
    name: 'title'
})
export class TitlePipe{

    transform(value: string, gender: string) : string {
        switch (gender.toLowerCase()) {
            case ('male'): {
                return 'Mr. ' + value;
            }

            case ('female'): {
                return 'Ms. ' + value;
            }

            default:
                return value;
        }
    }
    
}