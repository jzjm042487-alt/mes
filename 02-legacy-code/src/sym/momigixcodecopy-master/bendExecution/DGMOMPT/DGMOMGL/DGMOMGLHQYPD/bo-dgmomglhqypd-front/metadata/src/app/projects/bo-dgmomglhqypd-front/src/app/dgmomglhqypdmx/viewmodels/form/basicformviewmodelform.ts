
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '盘点任务',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momTaskCode_1e77938f_v67j',
        name: "{{momTaskCode_1e77938f_v67j}}",
        binding: 'momTaskCode',
        updateOn: 'blur',
        defaultI18nValue: '任务编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momTaskCode: FormControl;

    @NgFormControl({
        id: 'momWareHouseId_MomWareHouseId_MomWarehouseName_7f215f22_8v61',
        name: "{{momWareHouseId_MomWareHouseId_MomWarehouseName_7f215f22_8v61}}",
        binding: 'momWareHouseId.momWareHouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momWareHouseId_MomWareHouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momReservoirArea_MomReservoirArea_MomReservoirAreaName_972c3084_ypsh',
        name: "{{momReservoirArea_MomReservoirArea_MomReservoirAreaName_972c3084_ypsh}}",
        binding: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momReservoirArea_MomReservoirArea_MomReservoirAreaName: FormControl;

}