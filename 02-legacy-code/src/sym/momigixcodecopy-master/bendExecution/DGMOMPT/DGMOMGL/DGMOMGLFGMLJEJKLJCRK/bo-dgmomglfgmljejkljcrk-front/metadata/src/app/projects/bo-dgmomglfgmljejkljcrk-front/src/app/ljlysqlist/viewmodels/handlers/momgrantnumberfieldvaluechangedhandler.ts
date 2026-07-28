
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJLYSQLISTFrmControllerService as LJLYSQLISTFrmControllerService1 } from '../../services/ljlysqlist_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momGrantNumberFieldValueChanged'
})
export class momGrantNumberFieldValueChangedHandler extends CommandHandler {
    constructor(
        public _LJLYSQLISTFrmControllerService1: LJLYSQLISTFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momGrantNumberFieldValueChanged', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/sqsl}', 
                '{COMMAND~/params/ffsl}'
                    ];
            return this.invoke(this._LJLYSQLISTFrmControllerService1, 'momGrantNumberFieldValueChanged', args, context);
        });

    }
}