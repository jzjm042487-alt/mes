
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* saveclick */
    @NgDeclaration({
        name: 'saveclick',
        token: 'PerformanceAllocationWH-5601965697',
        params: {
        }
    })
    public saveclick() {  }
}