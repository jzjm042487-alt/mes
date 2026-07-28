
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { BatchEditService as BatchEditService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'dgmomglhcdymxcomponentviewmodelcheckCurrentRow1'
})
export class Modalcontainer0985designatedweldingmaterialsubstitutiondgmomglhcdymxcomponentviewmodelcheckCurrentRow1Handler extends CommandHandler {
    constructor(
        public _BatchEditService1: BatchEditService1
    ) {
        super();
    }

    schedule() {
        this.addTask('checkCurrentRow', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/frameId}', 
                '{COMMAND~/params/mapFields}', 
                '{COMMAND~/params/primaryKeyValue}'
                    ];
            return this.invoke(this._BatchEditService1, 'checkCurrentRow', args, context);
        });

    }
}