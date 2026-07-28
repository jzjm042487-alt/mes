
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { ApproveService as ApproveService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'datagridViewProcess1'
})
export class datagridViewProcess1Handler extends CommandHandler {
    constructor(
        public _ApproveService1: ApproveService1
    ) {
        super();
    }

    schedule() {
        this.addTask('viewProcess', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/procInstId}'
                    ];
            return this.invoke(this._ApproveService1, 'viewProcess', args, context);
        });

    }
}