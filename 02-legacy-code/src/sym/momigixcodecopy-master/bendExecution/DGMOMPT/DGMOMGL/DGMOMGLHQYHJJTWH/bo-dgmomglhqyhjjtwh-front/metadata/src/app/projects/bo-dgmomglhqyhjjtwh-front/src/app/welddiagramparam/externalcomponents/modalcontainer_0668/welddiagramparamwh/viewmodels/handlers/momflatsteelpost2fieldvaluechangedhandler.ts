
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { WeldDiagramParamWHFrmControllerService as WeldDiagramParamWHFrmControllerService1 } from '../../services/welddiagramparamwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momFlatSteelPost2FieldValueChanged'
})
export class Modalcontainer0668welddiagramparamwhmomFlatSteelPost2FieldValueChangedHandler extends CommandHandler {
    constructor(
        public _WeldDiagramParamWHFrmControllerService1: WeldDiagramParamWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momFlatSteelPost2FieldValueChanged', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._WeldDiagramParamWHFrmControllerService1, 'momFlatSteelPost2FieldValueChanged', args, context);
        });

    }
}