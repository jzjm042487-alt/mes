
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { GCJMhqyGZZXMaFrmControllerService as GCJMhqyGZZXMaFrmControllerService1 } from '../../services/gcjmhqygzzxma_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmyEdit2'
})
export class rootviewmodelmyEdit2Handler extends CommandHandler {
    constructor(
        public _GCJMhqyGZZXMaFrmControllerService1: GCJMhqyGZZXMaFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myEdit', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._GCJMhqyGZZXMaFrmControllerService1, 'myEdit', args, context);
        });

    }
}