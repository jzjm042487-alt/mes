
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击保存 */
    @NgDeclaration({
        name: 'saveClick',
        token: 'SketchLibraryWH-6036719099',
        params: {
        }
    })
    public saveClick() {  }
}