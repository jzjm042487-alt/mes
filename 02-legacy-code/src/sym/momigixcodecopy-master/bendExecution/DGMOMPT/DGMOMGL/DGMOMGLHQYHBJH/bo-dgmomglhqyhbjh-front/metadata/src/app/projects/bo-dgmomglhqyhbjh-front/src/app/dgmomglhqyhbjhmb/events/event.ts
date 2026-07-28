
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 保存点击 */
    @NgDeclaration({
        name: 'saveclick',
        token: 'DGMOMGLHQYHBJHMB-9234988878',
        params: {
        }
    })
    public saveclick() {  }
}