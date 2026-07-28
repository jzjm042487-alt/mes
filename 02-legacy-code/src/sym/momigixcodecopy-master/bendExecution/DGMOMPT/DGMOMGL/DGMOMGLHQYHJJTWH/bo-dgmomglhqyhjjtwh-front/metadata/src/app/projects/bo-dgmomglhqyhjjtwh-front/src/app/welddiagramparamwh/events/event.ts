
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击保存 */
    @NgDeclaration({
        name: 'SaveClilk',
        token: 'WeldDiagramParamWH-8459015332',
        params: {
        }
    })
    public SaveClilk() {  }
}