
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { WeldDiagramParamWHFrmControllerService as WeldDiagramParamWHFrmControllerService1 } from '../../services/welddiagramparamwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'basicformviewmodelmomISendValFieldValueChange1'
})
export class Modalcontainer0668welddiagramparamwhbasicformviewmodelmomISendValFieldValueChange1Handler extends CommandHandler {
    constructor(
        public _WeldDiagramParamWHFrmControllerService1: WeldDiagramParamWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momISendValFieldValueChange', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/val}'
                    ];
            return this.invoke(this._WeldDiagramParamWHFrmControllerService1, 'momISendValFieldValueChange', args, context);
        });

    }
}