
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '盘点任务',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momTaskCode',
        name: "{{momTaskCode_4cc0690f_ifr7}}",
        binding: 'momTaskCode',
        updateOn: 'blur',
        defaultI18nValue: '任务编号',
    })
    momTaskCode: FormControl;

    @NgFormControl({
        id: 'momWareHouseId.momWareHouseId_MomWarehouseName',
        name: "{{momWareHouseId_MomWareHouseId_MomWarehouseName_2f21225e_t519}}",
        binding: 'momWareHouseId.momWareHouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
    })
    momWareHouseId_MomWareHouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momInventoryState',
        name: "{{momInventoryState_5ebf5621_mvku}}",
        binding: 'momInventoryState',
        updateOn: 'change',
        defaultI18nValue: '盘点状态',
    })
    momInventoryState: FormControl;

    @NgFormControl({
        id: 'momDesignatedPeopleName',
        name: "{{momDesignatedPeopleName_30124fee_4jyj}}",
        binding: 'momDesignatedPeopleName',
        updateOn: 'blur',
        defaultI18nValue: '指定人员名称',
    })
    momDesignatedPeopleName: FormControl;

    @NgFormControl({
        id: 'momWareProcess',
        name: "{{momWareProcess_0e2c3bde_r0gc}}",
        binding: 'momWareProcess',
        updateOn: 'blur',
        defaultI18nValue: '盘点进度',
    })
    momWareProcess: FormControl;

    @NgFormControl({
        id: 'version',
        name: "{{version_9bdfd234_53t8}}",
        binding: 'version',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '时间',
    })
    version: FormControl;

    @NgFormControl({
        id: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        name: "{{momReservoirArea_MomReservoirArea_MomReservoirAreaName_190d6812_16po}}",
        binding: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
    })
    momReservoirArea_MomReservoirArea_MomReservoirAreaName: FormControl;

}