
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '烘焙计划模板',
    enableValidate: true
})

@Injectable()
export class Modalcontainer5178dgmomglhqyhbjhmbBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momWareHouseId_MomWareHouseId_MomWarehouseName_2de94ca2_fquh',
        name: "{{modalcontainer_4546_dgmomglhqyhbjhmblist_modalcontainer_5178_dgmomglhqyhbjhmb_momWareHouseId_MomWareHouseId_MomWarehouseName_2de94ca2_fquh}}",
        binding: 'momWareHouseId.momWareHouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momWareHouseId_MomWareHouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momTemplateName_ec3cd45c_cmuj',
        name: "{{modalcontainer_4546_dgmomglhqyhbjhmblist_modalcontainer_5178_dgmomglhqyhbjhmb_momTemplateName_ec3cd45c_cmuj}}",
        binding: 'momTemplateName',
        updateOn: 'blur',
        defaultI18nValue: '模板名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momTemplateName: FormControl;

}