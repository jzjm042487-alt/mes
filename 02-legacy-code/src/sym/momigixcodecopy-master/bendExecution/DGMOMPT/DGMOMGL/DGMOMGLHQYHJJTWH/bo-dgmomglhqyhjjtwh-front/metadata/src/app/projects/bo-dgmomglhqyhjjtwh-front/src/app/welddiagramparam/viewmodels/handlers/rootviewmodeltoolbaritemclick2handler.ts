
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { WeldDiagramParamFrmControllerService as WeldDiagramParamFrmControllerService1 } from '../../services/welddiagramparam_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodeltoolBarItemClick2'
})
export class rootviewmodeltoolBarItemClick2Handler extends CommandHandler {
    constructor(
        public _WeldDiagramParamFrmControllerService1: WeldDiagramParamFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('toolBarItemClick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/methods}'
                    ];
            return this.invoke(this._WeldDiagramParamFrmControllerService1, 'toolBarItemClick', args, context);
        });

    }
}