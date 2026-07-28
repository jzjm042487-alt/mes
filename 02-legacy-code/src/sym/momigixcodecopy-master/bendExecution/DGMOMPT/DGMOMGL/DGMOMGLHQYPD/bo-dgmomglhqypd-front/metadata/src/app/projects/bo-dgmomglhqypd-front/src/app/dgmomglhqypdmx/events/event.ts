
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击保存mx */
    @NgDeclaration({
        name: 'saveclick',
        token: 'DGMOMGLHQYPDMX-5713641302',
        params: {
        }
    })
    public saveclick() {  }
}