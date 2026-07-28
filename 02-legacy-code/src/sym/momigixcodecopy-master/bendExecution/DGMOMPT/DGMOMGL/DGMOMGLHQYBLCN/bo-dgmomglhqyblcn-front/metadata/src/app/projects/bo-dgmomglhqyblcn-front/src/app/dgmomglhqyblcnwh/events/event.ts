
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击保存 */
    @NgDeclaration({
        name: 'saveclick',
        token: 'DGMOMGLHQYBLCNWH-4133099939',
        params: {
        }
    })
    public saveclick() {  }
}